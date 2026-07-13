package com.sjgi.veeis.util;

import com.sjgi.veeis.dto.response.ApiResponse;

import java.time.LocalDateTime;

public class ResponseBuilder {

    public static <T> ApiResponse<T> success(String message, T data){

        ApiResponse<T> response=new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage(message);
        response.setData(data);
        response.setTimestamp(LocalDateTime.now());

        return response;

    }

}