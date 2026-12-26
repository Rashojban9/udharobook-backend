package com.rashoj.udharobook_backend.utils.globalResponse;

import org.springframework.http.ResponseEntity;

public class Response {
    public static <T> ResponseEntity<ApiResponse<T>> created(String message, T data){
        return ApiResponse.created(message,data);

    }
    public static <T> ResponseEntity<ApiResponse<T>> success(String message, T data){
        return ApiResponse.success(message,data);
    }
}
