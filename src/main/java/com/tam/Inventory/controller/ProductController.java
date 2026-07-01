package com.tam.Inventory.controller;

import com.tam.Inventory.dto.StockAdjustmentDto;
import com.tam.Inventory.entity.Product;
import com.tam.Inventory.entity.StockTransaction;
import com.tam.Inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        return new ResponseEntity<>(inventoryService.createProduct(product), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(inventoryService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getProductById(id));
    }

    @GetMapping("/{id}/stock")
    public ResponseEntity<Map<String, Integer>> getProductStock(@PathVariable Long id) {
        Product product = inventoryService.getProductById(id);
        return ResponseEntity.ok(Map.of("current_stock", product.getCurrentStock()));
    }

    @PostMapping("/{id}/stock-in")
    public ResponseEntity<Product> stockIn(@PathVariable Long id, @Valid @RequestBody StockAdjustmentDto dto) {
        return ResponseEntity.ok(inventoryService.stockIn(id, dto.getQuantity()));
    }

    @PostMapping("/{id}/stock-out")
    public ResponseEntity<Product> stockOut(@PathVariable Long id, @Valid @RequestBody StockAdjustmentDto dto) {
        return ResponseEntity.ok(inventoryService.stockOut(id, dto.getQuantity()));
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<StockTransaction>> getTransactionHistory(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getTransactionHistory(id));
    }
}