package com.yourration.backend.service;

import com.yourration.backend.dto.request.StockRequest;
import com.yourration.backend.entity.StockItem;
import com.yourration.backend.repository.StockItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockService {

    @Autowired
    private StockItemRepository stockItemRepository;

    // Return all stock items
    public List<StockItem> getAllStock() {
        return stockItemRepository.findAll();
    }

    // Create a new stock item
    public StockItem createStock(StockRequest request) {
        StockItem item = new StockItem();
        item.setItemName(request.getItemName());
        item.setQuantity(request.getQuantity());
        item.setThreshold(request.getThreshold());
        return stockItemRepository.save(item);
    }

    // Update an existing stock item
    public StockItem updateStock(Long id, StockRequest request) {
        StockItem item = stockItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock item not found"));
        item.setItemName(request.getItemName());
        item.setQuantity(request.getQuantity());
        item.setThreshold(request.getThreshold());
        return stockItemRepository.save(item);
    }

    // Delete a stock item by id
    public void deleteStock(Long id) {
        if (!stockItemRepository.existsById(id)) {
            throw new RuntimeException("Stock item not found");
        }
        stockItemRepository.deleteById(id);
    }

    // Return items where quantity is less than or equal to threshold
    public List<StockItem> getLowStock() {
        List<StockItem> all = stockItemRepository.findAll();
        List<StockItem> low = new ArrayList<>();
        for (StockItem item : all) {
            if (item.getQuantity() != null
                    && item.getThreshold() != null
                    && item.getQuantity() <= item.getThreshold()) {
                low.add(item);
            }
        }
        return low;
    }
}
