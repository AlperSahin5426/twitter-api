package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Retweet;

public interface RetweetService {
    Retweet retweetLe(Retweet retweet, Long tweetId, String username);
    void delete(Long id,String username);
}
