package com.restdemo.dto;

import lombok.Data;

@Data
public class ApiResponse {
    private String message;
    private int status;
    private Object data;
}
