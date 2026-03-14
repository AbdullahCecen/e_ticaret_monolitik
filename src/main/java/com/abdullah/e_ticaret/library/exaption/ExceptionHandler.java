package com.abdullah.e_ticaret.library.exaption;

import com.abdullah.e_ticaret.library.response.BaseResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {
    @org.springframework.web.bind.annotation.ExceptionHandler(MyException.class)
    public BaseResponse handleRuntimeException(MyException e) {
        BaseResponse response = new BaseResponse();
        response.setStatusCode(404);
        response.setMessage(e.message);

        return response;
    }

}
