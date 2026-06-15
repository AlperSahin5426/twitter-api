package com.workintech.twitter_api.controller;

import com.workintech.twitter_api.entity.Like;
import com.workintech.twitter_api.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/like")
public class LikeController {

    private LikeService likeService;

    @Autowired
    public LikeController(LikeService likeService){
        this.likeService=likeService;
    }

    /*
    http://localhost:3000/like/[POST] => Bir tweete bir kullanıcı tarafından like atılmasını sağlar.
        {}
     */
    @PostMapping("/{tweetId}")
    public Like likeAt(@PathVariable Long tweetId, @RequestBody Like like) {
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        return likeService.likeAt(like, tweetId, currentUserName);
    }
    /*
    http://localhost:3000/dislike/[POST] => Bir tweete bir kullanıcı tarafından like atıldıysa bunun silinmesini sağlar.
    http://localhost:3000/like/dislike/2
     */
    @PostMapping("/dislike/{id}")
    public void dislike(@PathVariable Long id) {
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        likeService.dislike(id, currentUserName);
    }}
