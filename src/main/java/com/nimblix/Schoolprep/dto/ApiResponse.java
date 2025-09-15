package com.nimblix.Schoolprep.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Generic API Response DTO for wrapping responses in a consistent format.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private String status;   // success | error | warning | info
    private String message;
    private T data;

    // ✅ Factory methods for convenience
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>("success", message, data);
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>("success", message, null);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>("error", message, null);
    }

    public static <T> ApiResponse<T> warning(String message, T data) {
        return new ApiResponse<>("warning", message, data);
    }

    public static <T> ApiResponse<T> info(String message, T data) {
        return new ApiResponse<>("info", message, data);
    }
}
