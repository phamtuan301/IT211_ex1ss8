package com.example.ex1ss8.service;

import com.example.ex1ss8.dto.InventoryResponseDTO;

public interface ProductService {

    void stockIn(String sku,
                 Integer quantity,
                 String username,
                 String role);

    void stockOut(String sku,
                  Integer quantity,
                  String username,
                  String role);

    InventoryResponseDTO inspectInventory();

    void deleteProduct(Long id,
                       String username,
                       String role);
}