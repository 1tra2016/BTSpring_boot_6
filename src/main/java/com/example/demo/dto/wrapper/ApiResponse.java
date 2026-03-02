package com.example.demo.dto.wrapper;

import lombok.*;

@Getter
@Setter
public class ApiResponse<T> {

    private Boolean success;
    private String message;
    private T data;
}