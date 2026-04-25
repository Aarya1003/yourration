package com.yourration.backend.controller;

import com.yourration.backend.dto.request.StockRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class StockController {

    @Autowired
    private StockService stockService;

    // Both USER and ADMIN can view all stock items
    @GetMapping("/api/stock")
    public ResponseEntity<ApiResponse> getAllStock() {
        Object result = stockService.getAllStock();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Admin creates a new stock item
    @PostMapping("/api/admin/stock")
    public ResponseEntity<ApiResponse> createStock(@RequestBody StockRequest request) {
        Object result = stockService.createStock(request);
        return ResponseEntity.ok(new ApiResponse(true, "Stock item created", result));
    }

    // Admin updates an existing stock item
    @PutMapping("/api/admin/stock/{id}")
    public ResponseEntity<ApiResponse> updateStock(@PathVariable Long id,
                                                   @RequestBody StockRequest request) {
        Object result = stockService.updateStock(id, request);
        return ResponseEntity.ok(new ApiResponse(true, "Stock item updated", result));
    }

    // Admin deletes a stock item
    @DeleteMapping("/api/admin/stock/{id}")
    public ResponseEntity<ApiResponse> deleteStock(@PathVariable Long id) {
        stockService.deleteStock(id);
        return ResponseEntity.ok(new ApiResponse(true, "Stock item deleted", null));
    }

    // Admin views low stock items
    @GetMapping("/api/admin/stock/low-stock")
    public ResponseEntity<ApiResponse> getLowStock() {
        Object result = stockService.getLowStock();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }
}
