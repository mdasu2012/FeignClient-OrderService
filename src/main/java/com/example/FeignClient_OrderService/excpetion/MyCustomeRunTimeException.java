package com.example.FeignClient_OrderService.excpetion;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;

public class MyCustomeRunTimeException extends  RuntimeException{

    private  final HttpStatusCode statusCode;
    private  final HttpHeaders headers;

    public MyCustomeRunTimeException(HttpStatusCode statusCode, HttpHeaders headers) {
        this.statusCode = statusCode;
        this.headers = headers;
    }

}
