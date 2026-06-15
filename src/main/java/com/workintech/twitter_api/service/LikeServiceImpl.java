package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Like;
import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.entity.User;
import com.workintech.twitter_api.repository.LikeRepository;
import com.workintech.twitter_api.repository.TweetRepository;
import com.workintech.twitter_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LikeServiceImpl implements LikeService{

    private LikeRepository likeRepository;
    private TweetRepository tweetRepository;
    private UserRepository userRepository;


    @Autowired
    public LikeServiceImpl(LikeRepository likeRepository,TweetRepository tweetRepository,UserRepository userRepository){
        this.likeRepository=likeRepository;
        this.tweetRepository=tweetRepository;
        this.userRepository=userRepository;
    }

    @Override
    public Like likeAt(Like like, Long tweetId, String username) {
        Optional<Tweet> optionalTweet = tweetRepository.findById(tweetId);
        Optional<User> optionalUser = userRepository.findByUserName(username);

        if (optionalTweet.isPresent() && optionalUser.isPresent()) {
            like.setTweet(optionalTweet.get());
            like.setUser(optionalUser.get());

            return likeRepository.save(like);
        } else {
            throw new RuntimeException("Tweet veya Kullanıcı bulunamadı!");
        }
    }

    @Override
    public void dislike(Long id, String username) {
        Optional<Like> likeOptional = likeRepository.findById(id);

        if (likeOptional.isPresent()) {
            Like like = likeOptional.get();

            String begeniyiAtanKullanici = like.getUser().getUserName();

            if (username.equals(begeniyiAtanKullanici)) {
                likeRepository.delete(like);
            } else {
                throw new RuntimeException("Bu beğeniyi geri almaya yetkiniz yok Sadece kendi beğeninizi kaldırabilirsiniz.");
            }
        } else {
            throw new RuntimeException("Geri alınacak like bulunamadı!");
        }
    }
}
