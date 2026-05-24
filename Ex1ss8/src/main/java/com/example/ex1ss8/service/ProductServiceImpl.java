package com.example.ex1ss8.service;

import com.example.ex1ss8.dto.InventoryResponseDTO;
import com.example.ex1ss8.exception.InsufficientStockException;
import com.example.ex1ss8.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public void stockIn(String sku,
                        Integer quantity,
                        String username,
                        String role) {

        int updated = productRepository
                .stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Product not found");
        }
    }

    @Override
    public void stockOut(String sku,
                         Integer quantity,
                         String username,
                         String role) {

        int updated = productRepository
                .stockOut(sku, quantity);

        if (updated == 0) {
            throw new InsufficientStockException(
                    "Insufficient stock or product not found"
            );
        }
    }

    @Override
    public InventoryResponseDTO inspectInventory() {

        return new InventoryResponseDTO(
                productRepository.totalQuantity(),
                productRepository.totalValue()
        );
    }

    @Override
    public void deleteProduct(Long id,
                              String username,
                              String role) {

        productRepository.deleteById(id);
    }
}