package br.leetjourney.taskflowapi.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        String message,
        T data,
        LocalDateTime timestamp
) {


    public static <T>ApiResponse<T> ok(T data){
        return new ApiResponse<>(true,null,data,LocalDateTime.now());
    }


    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, data, LocalDateTime.now());
    }

    public static <T> ApiResponse<T> created(T data) {
        return new ApiResponse<>(true, "Resource created successfully", data, LocalDateTime.now());
    }

    public static ApiResponse<Void> noContent(String message) {
        return new ApiResponse<>(true, message, null, LocalDateTime.now());
    }

    public static ApiResponse<Void> error(String message) {
        return new ApiResponse<>(false, message, null, LocalDateTime.now());
    }

}
