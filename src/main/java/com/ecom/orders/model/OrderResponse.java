package com.ecom.orders.model;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response DTO for order")
public record OrderResponse(@Schema(description = "Order ID", example = "501") Long orderId,
		@Schema(description = "User ID who placed the order", example = "101") Long userId,
		@Schema(description = "Product ID ordered", example = "1") Long productId,
		@Schema(description = "Quantity ordered", example = "2") Integer quantity,
		@Schema(description = "Total price for the order", example = "119999.98") BigDecimal totalPrice,
		@Schema(description = "Order status", example = "PLACED") String status) {
}
