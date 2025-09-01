package com.xinhao.solusdiary.response;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private int status_code;
    private String status_message;
    private T data;

    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setStatus_code(0);
        resp.setStatus_message("success");
        resp.setData(data);
        return resp;
    }
    public static <T> ApiResponse<T> empty() {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setStatus_code(10001);
        resp.setStatus_message("empty");
        resp.setData(null);
        return resp;
    }
    public static <T> ApiResponse<T> error(int code, String msg) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setStatus_code(code);
        resp.setStatus_message(msg);
        resp.setData(null);
        return resp;
    }
} 