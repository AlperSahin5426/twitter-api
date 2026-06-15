package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Tweet;

import java.util.List;

public interface TweetService {
    Tweet save(Tweet tweet,String username);
    Tweet findById(Long id);
    List<Tweet> findByUserId(Long userId);
    Tweet update(Long id, Tweet tweet,String username);
    void delete(Long id, String username);

}
