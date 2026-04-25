package com.yourration.backend.service;

import com.yourration.backend.dto.request.VoteRequest;
import com.yourration.backend.dto.request.VotingWindowRequest;
import com.yourration.backend.dto.response.VotingResultResponse;
import com.yourration.backend.entity.StockItem;
import com.yourration.backend.entity.User;
import com.yourration.backend.entity.Vote;
import com.yourration.backend.entity.VotingWindow;
import com.yourration.backend.repository.StockItemRepository;
import com.yourration.backend.repository.VoteRepository;
import com.yourration.backend.repository.VotingWindowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VotingService {

    @Autowired
    private VotingWindowRepository votingWindowRepository;

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private StockItemRepository stockItemRepository;

    // Create a new active voting window
    public VotingWindow createVotingWindow(VotingWindowRequest request) {
        // close existing active window if any
        votingWindowRepository.findByIsActiveTrue().ifPresent(w -> {
            w.setIsActive(false);
            votingWindowRepository.save(w);
        });
        VotingWindow window = new VotingWindow();
        window.setStartDate(request.getStartDate());
        window.setEndDate(request.getEndDate());
        window.setIsActive(true);
        return votingWindowRepository.save(window);
    }

    // Close a voting window by setting isActive to false
    public VotingWindow closeVotingWindow(Long id) {
        VotingWindow window = votingWindowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voting window not found"));
        window.setIsActive(false);
        return votingWindowRepository.save(window);
    }

    // Return the currently active voting window if any
    public VotingWindow getActiveWindow() {
        return votingWindowRepository.findByIsActiveTrue()
                .orElseThrow(() -> new RuntimeException("No active voting window"));
    }

    // Record a vote for a stock item within the active window
    public Vote castVote(User user, VoteRequest request) {
        VotingWindow window = votingWindowRepository.findByIsActiveTrue()
                .orElseThrow(() -> new RuntimeException("Voting window not active"));
        StockItem item = stockItemRepository.findById(request.getStockItemId())
                .orElseThrow(() -> new RuntimeException("Stock item not found"));
        if (voteRepository.findByUserIdAndStockItemIdAndVotingWindowId(
                user.getId(), item.getId(), window.getId()).isPresent()) {
            throw new RuntimeException("Already voted for this item");
        }
        Vote vote = new Vote();
        vote.setUser(user);
        vote.setStockItem(item);
        vote.setVotingWindow(window);
        vote.setRequestedQuantity(request.getRequestedQuantity());
        return voteRepository.save(vote);
    }

    // Return voting results grouped by stock item
    public List<VotingResultResponse> getVotingResults() {
        List<StockItem> items = stockItemRepository.findAll();
        List<VotingResultResponse> results = new ArrayList<>();
        for (StockItem item : items) {
            List<Vote> votes = voteRepository.findByStockItemId(item.getId());
            double total = 0.0;
            for (Vote v : votes) {
                if (v.getRequestedQuantity() != null) total += v.getRequestedQuantity();
            }
            results.add(new VotingResultResponse(
                    item.getId(), item.getItemName(), total, votes.size()));
        }
        return results;
    }
}
