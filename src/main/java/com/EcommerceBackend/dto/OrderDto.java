package com.EcommerceBackend.dto;

import lombok.Data;

@Data
public class OrderDto {

    private Long userId;
    private Long productId;
    private int quantity;
}
