package com.workintech.twitter_api.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<TwitterErrorResponse> handleException(TwitterException twitterException){
        TwitterErrorResponse errorResponse
                = new TwitterErrorResponse(twitterException.getStatus().value(),
                twitterException.getMessage(),System.currentTimeMillis());
        return new ResponseEntity<>(errorResponse,twitterException.getStatus());
    }

    @ExceptionHandler
    public ResponseEntity<TwitterErrorResponse> handleException(Exception exception){
        TwitterErrorResponse errorResponse = new TwitterErrorResponse(
                HttpStatus.BAD_REQUEST.value(), exception.getMessage(), System.currentTimeMillis());
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);

    }
}
