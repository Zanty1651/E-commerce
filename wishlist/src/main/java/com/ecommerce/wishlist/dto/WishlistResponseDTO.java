package com.ecommerce.wishlist.dto;

import lombok.Data;

@Data
public class WishlistResponseDTO {
    private Long productId;
    private String productName;
    private Double price;
    private boolean outOfStockWarning;
}
