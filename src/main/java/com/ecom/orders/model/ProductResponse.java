package com.ecom.orders.model;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response DTO for product")
public record ProductResponse(@Schema(description = "Product ID", example = "1") Long id,
		@Schema(description = "Product name", example = "Laptop") String name,
		@Schema(description = "Product description", example = "16GB RAM, Intel i7") String description,
		@Schema(description = "Price of the product", example = "59999.99") BigDecimal price,
		@Schema(description = "Available stock quantity", example = "100") Integer stock) {
}
