package com.workintech.twitter_api.exceptions;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TwitterErrorResponse {
    private int status;
    private String message;
    private long timestamp;
}
