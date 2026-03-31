package com.ecom.orders.model;

import java.time.Instant;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Standard API response wrapper")
public record APIResponse<T>(
        @Schema(description = "Indicates success or failure", example = "true")
        boolean success,
        @Schema(description = "Message describing the result", example = "Resource retrieved successfully")
        String message,
        @Schema(description = "Data returned by the API")
        T data,
        @Schema(description = "Metadata including timestamp and version")
        Metadata metadata
) {
    public static <T> APIResponse<T> success(T data, String message, String version) {
        return new APIResponse<>(true, message, data, new Metadata(Instant.now().toString(), version));
    }

    public static <T> APIResponse<T> failure(String message, String version) {
        return new APIResponse<>(false, message, null, new Metadata(Instant.now().toString(), version));
    }
}
