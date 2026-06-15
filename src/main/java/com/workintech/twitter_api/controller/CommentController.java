package com.workintech.twitter_api.controller;

import com.workintech.twitter_api.entity.Comment;
import com.workintech.twitter_api.entity.Retweet;
import com.workintech.twitter_api.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {

    private CommentService commentService;

    @Autowired
    public CommentController(CommentService commentService){
        this.commentService=commentService;
    }
    /*
    http://localhost:3000/comment/6 => Bir tweete bir kullanıcı tarafından yorum yazılmasını sağlar.
        {
    "content": "yorum attim"
         }
     */
    @PostMapping("/{tweetId}")
    public Comment save(@PathVariable Long tweetId, @RequestBody Comment comment) {
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        return commentService.save(comment, tweetId, currentUserName);
    }
    @GetMapping("/{id}")
    public Comment findById(@PathVariable Long id){
       return commentService.findById(id);
    }
    /*
    http://localhost:3000/comment/:id[PUT] => Bir tweete bir kullanıcı tarafından yapılan yorumun update edilmesine olanak sağlar.

     */
    @PutMapping("/{id}")
    public Comment update(@PathVariable Long id,@RequestBody Comment comment){
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        return commentService.update(id, comment,currentUserName);
    }
    /*
    http://localhost:3000/comment/:id[DELETE] => Bir tweete bir kullanıcı tarafından yapılan yorumun silinmesini sağlar(Sadece tweet sahibi veya yorum sahibi ilgili yorumu silebilmelidir).

     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        org.springframework.security.core.Authentication authentication =
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        String currentUserName = authentication.getName();

        commentService.delete(id,currentUserName);
    }

}
