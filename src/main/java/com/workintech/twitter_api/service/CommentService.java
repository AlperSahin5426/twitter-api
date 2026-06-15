package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Comment;

public interface CommentService {
    Comment save(Comment comment,Long tweetId, String username);
    Comment findById(Long id);
    Comment update(Long id,Comment comment,String currentUserName);
    void delete(Long id,String username);
}
