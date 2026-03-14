package com.abdullah.e_ticaret.library.response;

import lombok.Data;

@Data
public class BaseResponse<T> {
    private int statusCode = 200;
    private String message = "Başarılı";
    private T data;

    public static <T> BaseResponse<T> success(T data) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setStatusCode(200);
        response.setMessage("Başarılı");
        response.setData(data);
        return response;
    }

    public static <T> BaseResponse<T> error(int statusCode, String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setStatusCode(statusCode);
        response.setMessage(message);
        return response;
    }
}
