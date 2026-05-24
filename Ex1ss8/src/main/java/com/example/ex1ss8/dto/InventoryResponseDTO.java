package com.example.ex1ss8.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryResponseDTO {

    private Long totalQuantity;

    private Double totalValue;
}