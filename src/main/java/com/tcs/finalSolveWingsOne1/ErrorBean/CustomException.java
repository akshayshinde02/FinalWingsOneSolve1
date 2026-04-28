package com.tcs.finalSolveWingsOne1.ErrorBean;


import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException {

    String msg;
    HttpStatus httpStatus;

    @Override
    public String toString() {
        return "CustomException{" +
                "msg='" + msg + '\'' +
                ", httpStatus=" + httpStatus +
                '}';
    }

    public CustomException(HttpStatus httpStatus, String msg) {
        this.msg = msg;
        this.httpStatus = httpStatus;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public CustomException(String msg) {
        this.msg = msg;
    }


}
