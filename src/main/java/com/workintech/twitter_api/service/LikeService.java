package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Like;

public interface LikeService {
    Like likeAt(Like like,Long tweetId, String username);
    void dislike(Long id,String username);
}
