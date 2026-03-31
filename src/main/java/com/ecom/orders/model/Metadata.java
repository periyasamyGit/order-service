package com.ecom.orders.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Metadata for API responses")
public record Metadata(@Schema(description = "Response timestamp", example = "2026-03-25T21:42:01Z") String timestamp,
		@Schema(description = "API version", example = "v1") String version) {
}