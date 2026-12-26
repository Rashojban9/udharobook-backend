package com.rashoj.udharobook_backend.utils.globalResponse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private int status;
    private String message;
    private T data;
    private LocalDateTime timestamp;
    public static <T> ResponseEntity<ApiResponse<T>> success(String message, T data){
        ApiResponse<T> response=new ApiResponse<T>(200,message,data,LocalDateTime.now());
        return ResponseEntity.status(200).body(response);
    }
    public static <T>ResponseEntity<ApiResponse<T>> created(String message,T data){
        ApiResponse<T> response=new ApiResponse<T>(201,message,data,LocalDateTime.now());
        return ResponseEntity.status(201).body(response);
    }

}
