package com.example.ex1ss8.controller;

import com.example.ex1ss8.dto.*;
import com.example.ex1ss8.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public String stockIn(
            @Valid @RequestBody StockRequestDTO dto,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        productService.stockIn(
                dto.getSku(),
                dto.getQuantity(),
                username,
                role
        );

        return "Stock in success";
    }

    @PostMapping("/stock-out")
    public String stockOut(
            @Valid @RequestBody StockRequestDTO dto,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        productService.stockOut(
                dto.getSku(),
                dto.getQuantity(),
                username,
                role
        );

        return "Stock out success";
    }

    @GetMapping("/inspect")
    public InventoryResponseDTO inspect() {
        return productService.inspectInventory();
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        productService.deleteProduct(
                id,
                username,
                role
        );

        return "Deleted";
    }
}