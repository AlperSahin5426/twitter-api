package com.workintech.twitter_api.service;


import com.workintech.twitter_api.entity.AppUser;
import com.workintech.twitter_api.entity.Comment;
import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.entity.User;
import com.workintech.twitter_api.repository.AppUserRepository;
import com.workintech.twitter_api.repository.CommentRepository;
import com.workintech.twitter_api.repository.TweetRepository;
import com.workintech.twitter_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService{

    private CommentRepository commentRepository;
    private TweetRepository tweetRepository;
    private UserRepository userRepository;

    @Autowired
    public CommentServiceImpl(CommentRepository commentRepository,TweetRepository tweetRepository,UserRepository userRepository){
        this.commentRepository=commentRepository;
        this.tweetRepository=tweetRepository;
        this.userRepository=userRepository;
    }




    @Override
    public Comment save(Comment comment, Long tweetId, String username) {
        Optional<Tweet> optionalTweet = tweetRepository.findById(tweetId);

        Optional<User> optionalUser = userRepository.findByUserName(username);

        if (optionalTweet.isPresent() && optionalUser.isPresent()) {
            comment.setTweet(optionalTweet.get());
            comment.setUser(optionalUser.get());
            return commentRepository.save(comment);
        } else {
            throw new RuntimeException("Tweet veya Kullanıcı bulunamadı!");
        }
    }
    @Override
    public Comment findById(Long id) {
        Optional<Comment> optionalComment = commentRepository.findById(id);
        if (optionalComment.isPresent()){
            return optionalComment.get();
        }
        else{
            throw new RuntimeException("id bulamadim");
        }
    }

    @Override
    public Comment update(Long id, Comment comment, String currentUserName) {
        Optional<Comment> optionalComment = commentRepository.findById(id);

        if (optionalComment.isPresent()) {
            Comment existingComment = optionalComment.get();

            if (existingComment.getUser().getUserName().equals(currentUserName)) {
                existingComment.setContent(comment.getContent());
                return commentRepository.save(existingComment);
            } else {
                throw new RuntimeException("Bu yorumu güncellemeye yetkiniz yok! Sadece kendi yorumunuzu güncelleyebilirsiniz.");
            }

        } else {
            throw new RuntimeException("Güncellenecek yorum bulunamadı!");
        }
    }


    @Override
    public void delete(Long id, String username) {
        Optional<Comment> optionalComment = commentRepository.findById(id);

        if (optionalComment.isPresent()) {
            Comment comment = optionalComment.get();

            String yorumSahibi = comment.getUser().getUserName();
            String tweetSahibi = comment.getTweet().getUser().getUserName();

            if (username.equals(yorumSahibi) || username.equals(tweetSahibi)) {
                commentRepository.delete(comment);
            } else {
                throw new RuntimeException("Bu yorumu silmeye yetkiniz yoktur! Sadece yorum sahibi veya tweet sahibi silebilir.");
            }
        } else {
            throw new RuntimeException("Silinecek yorum bulunamadı!");
        }
    }
}
