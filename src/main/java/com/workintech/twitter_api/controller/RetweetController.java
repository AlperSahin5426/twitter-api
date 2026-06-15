package com.workintech.twitter_api.controller;

import com.workintech.twitter_api.entity.Retweet;
import com.workintech.twitter_api.service.RetweetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/retweet")
public class RetweetController {

   private RetweetService retweetService;

   @Autowired
   public RetweetController(RetweetService retweetService){
       this.retweetService=retweetService;
   }


   /*
   http://localhost:3000/retweet/[POST] => Bir tweetin bir kullanıcı tarafından retweet edilmesini sağlar.(Twitter üzerinden retweet özelliğini test ediniz.)
{
}
    */
    @PostMapping("/{tweetId}")
    public Retweet retweetLe(@PathVariable Long tweetId, @RequestBody Retweet retweet){
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        return retweetService.retweetLe(retweet, tweetId, currentUserName);
    }


    /*
    http://localhost:3000/retweet/:id[DELETE] => Retweet edilmiş bir tweetin silinmesi sağlanmalıdır.
    bos olucak
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        retweetService.delete(id, currentUserName);
    }
}
