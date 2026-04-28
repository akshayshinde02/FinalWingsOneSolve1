package com.tcs.finalSolveWingsOne1.Controller;


import com.tcs.finalSolveWingsOne1.ErrorBean.CustomException;
import com.tcs.finalSolveWingsOne1.ErrorBean.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException e) {
        ErrorResponse errorResponse = new ErrorResponse(e.getHttpStatus(), e.getMsg());
        return new ResponseEntity<>(errorResponse,errorResponse.getStatus());
    }


}
