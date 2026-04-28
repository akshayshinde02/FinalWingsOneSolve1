package com.tcs.finalSolveWingsOne1.ErrorBean;


import org.springframework.http.HttpStatus;

public class ErrorResponse {


    HttpStatus status;
    String msg;

    Long timeMill;

    public ErrorResponse(HttpStatus status, String msg) {
        this.status = status;
        this.msg = msg;
        this.timeMill = System.currentTimeMillis();
    }


    public ErrorResponse() {
    }

    @Override
    public String toString() {
        return "ErrorResponse{" +
                "status=" + status +
                ", msg='" + msg + '\'' +
                ", timeMill=" + timeMill +
                '}';
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Long getTimeMill() {
        return timeMill;
    }

    public void setTimeMill(Long timeMill) {
        this.timeMill = timeMill;
    }


}
