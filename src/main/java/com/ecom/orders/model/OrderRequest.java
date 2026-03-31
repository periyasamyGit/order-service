package com.ecom.orders.model;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Request DTO to create an order")
public record OrderRequest(
		@NotNull(message = "User ID is required") @Schema(description = "User ID placing the order", example = "101", requiredMode = RequiredMode.REQUIRED) Long userId,

		@NotNull(message = "Product ID is required") @Schema(description = "Product ID to order", example = "1", requiredMode = RequiredMode.REQUIRED) Long productId,

		@NotNull(message = "Quantity is required") @Min(value = 1, message = "Quantity must be at least 1") @Schema(description = "Quantity of product to order", example = "2", requiredMode = RequiredMode.REQUIRED) Integer quantity) {
}
