package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Retweet;
import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.entity.User;
import com.workintech.twitter_api.repository.RetweetRepository;
import com.workintech.twitter_api.repository.TweetRepository;
import com.workintech.twitter_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RetweetServiceImpl implements RetweetService{

    private RetweetRepository retweetRepository;
    private TweetRepository tweetRepository;
    private UserRepository userRepository;

    @Autowired
    public RetweetServiceImpl(RetweetRepository retweetRepository,TweetRepository tweetRepository,UserRepository userRepository){
        this.retweetRepository=retweetRepository;
        this.tweetRepository=tweetRepository;
        this.userRepository=userRepository;
    }

    @Override
    public Retweet retweetLe(Retweet retweet, Long tweetId, String username) {
        Optional<Tweet> optionalTweet = tweetRepository.findById(tweetId);
        Optional<User> optionalUser = userRepository.findByUserName(username);

        if (optionalTweet.isPresent() && optionalUser.isPresent()) {
            retweet.setTweet(optionalTweet.get());
            retweet.setUser(optionalUser.get());

            return retweetRepository.save(retweet);
        } else {
            throw new RuntimeException("Tweet veya Kullanıcı bulunamadı!");
        }
    }

    @Override
    public void delete(Long id, String username) {
        Optional<Retweet> optionalRetweet = retweetRepository.findById(id);

        if (optionalRetweet.isPresent()) {
            Retweet retweet = optionalRetweet.get();

            String retweetYapanKullanici = retweet.getUser().getUserName();

            if (username.equals(retweetYapanKullanici)) {
                retweetRepository.delete(retweet);
            } else {
                throw new RuntimeException("Bu retweet'i silmeye yetkiniz yok! Sadece kendi retweetinizi silebilirsiniz.");
            }
        } else {
            throw new RuntimeException("Silinecek retweet bulunamadı!");
        }
    }
}
