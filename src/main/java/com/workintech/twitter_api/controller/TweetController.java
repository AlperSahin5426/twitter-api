package com.workintech.twitter_api.controller;


import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.repository.AppUserRepository;
import com.workintech.twitter_api.repository.TweetRepository;
import com.workintech.twitter_api.service.TweetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tweet")
public class TweetController {

    private TweetService tweetService;
    private AppUserRepository appUserRepository;

    @Autowired
    public TweetController(TweetService tweetService,AppUserRepository appUserRepository){
        this.tweetService= tweetService;
        this.appUserRepository=appUserRepository;
    }
    //   http://localhost:3000/tweet[POST]
    /*
    {
    "content": "tweet atma"}
     */
    @PostMapping
    public Tweet save(@RequestBody Tweet tweet){
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        return tweetService.save(tweet, currentUserName);
    }
    /*
        http://localhost:3000/tweet/findById[GET] => Bir tweet için tüm bilgilerini getirmelidir.
        http://localhost:3000/tweet/findById/2
     */
    @GetMapping("/findById/{id}")
    public Tweet findById(@PathVariable Long id){
        return tweetService.findById(id);
    }
    /*
    http://localhost:3000/tweet/findByUserId[GET] => Bir kullanıcının tüm tweetlerini getirmelidir.
    http://localhost:3000/tweet/findByUserId/1     */
    @GetMapping("/findByUserId/{userId}")
    public List<Tweet> findByUserId(@PathVariable Long userId){
       return tweetService.findByUserId(userId);
    }
    //http://localhost:3000/tweet/:id[PUT] => Bir tweet üzerinde değiştirelecek kısımları update etmek için kullanılmalıdır.
    //      http://localhost:3000/tweet/2
    @PutMapping("/{id}")
    Tweet update(@PathVariable Long id, @RequestBody Tweet tweet){
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();
       return tweetService.update(id,tweet,currentUserName);
    }

    /*
    http://localhost:3000/tweet/:id[DELETE] => Id bilgisi verilen tweeti silmek için kullanılır.(Sadece tweet sahibi ilgili tweeti silebilimelidir.)
     */
    @DeleteMapping("/{id}")
    void delete(@PathVariable Long id){
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();
        tweetService.delete(id,currentUserName);
    }


}
