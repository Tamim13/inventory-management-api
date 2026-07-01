package com.tam.Inventory.service;

import com.tam.Inventory.entity.Product;
import com.tam.Inventory.entity.StockTransaction;
import com.tam.Inventory.entity.TransactionType;
import com.tam.Inventory.repository.ProductRepository;
import com.tam.Inventory.repository.StockTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StockTransactionRepository transactionRepository;

    public Product createProduct(Product product) {
        if(productRepository.findBySku(product.getSku()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "SKU already exists");
        }
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @Transactional
    public Product stockIn(Long productId, Integer quantity) {
        if (quantity <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        Product product = getProductById(productId);
        product.setCurrentStock(product.getCurrentStock() + quantity);
        productRepository.save(product);

        StockTransaction transaction = new StockTransaction(product, quantity, TransactionType.STOCK_IN);
        transactionRepository.save(transaction);

        return product;
    }

    @Transactional
    public Product stockOut(Long productId, Integer quantity) {
        if (quantity <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        Product product = getProductById(productId);

        if (product.getCurrentStock() < quantity) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient stock available");
        }

        product.setCurrentStock(product.getCurrentStock() - quantity);
        productRepository.save(product);

        StockTransaction transaction = new StockTransaction(product, quantity, TransactionType.STOCK_OUT);
        transactionRepository.save(transaction);

        return product;
    }

    public List<StockTransaction> getTransactionHistory(Long productId) {
        // Verifies product existence first
        getProductById(productId);
        return transactionRepository.findByProductIdOrderByCreatedAtDesc(productId);
    }
}