package com.workintech.twitter_api.service;

import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.entity.User;
import com.workintech.twitter_api.repository.TweetRepository;
import com.workintech.twitter_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TweetServiceImpl implements TweetService{

    private UserRepository userRepository;
    private TweetRepository tweetRepository;

    @Autowired
    public TweetServiceImpl(TweetRepository tweetRepository,UserRepository userRepository){
        this.tweetRepository=tweetRepository;
        this.userRepository=userRepository;
    }

    @Override
    public Tweet save(Tweet tweet,String username) {
        User currentUser = userRepository.findByUserName(username)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı: " + username));
        tweet.setUser(currentUser);
        return tweetRepository.save(tweet);
    }

    @Override
    public Tweet findById(Long id) {
        Optional<Tweet> optionalTweet = tweetRepository.findById(id);
        if (optionalTweet.isPresent()){
            return optionalTweet.get();
        }
        else{
            throw new RuntimeException("oyle bir tweet yok");
        }
    }

    @Override
    public List<Tweet> findByUserId(Long userId) {
        Optional<User> optionalUser= userRepository.findById(userId);
        if (optionalUser.isPresent()){
            User user = optionalUser.get();
            return user.getTweet();
        }
        else{
            throw new RuntimeException("liste yok");
        }
    }

    @Override
    public Tweet update(Long id, Tweet tweet, String username) {
        Tweet existingTweet = tweetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Güncellenecek tweet bulunamadı"));

        if (!existingTweet.getUser().getUserName().equals(username)) {
            throw new RuntimeException("Bu tweeti güncellemeye yetkiniz yok! Sadece kendi tweetlerinizi düzenleyebilirsiniz.");
        }

        existingTweet.setContent(tweet.getContent());
        return tweetRepository.save(existingTweet);
    }

    @Override
    public void delete(Long id, String username) {
    Optional<Tweet> optionalTweet = tweetRepository.findById(id);
    if (optionalTweet.isPresent()){
        Tweet tweet = optionalTweet.get();
        if (!tweet.getUser().getUserName().equals(username)) {
            throw new RuntimeException("Bu tweet size ait değil! Sadece kendi tweetlerinizi silebilirsiniz.");
        }
        tweetRepository.delete(tweet);
    }
    else{
        throw new RuntimeException("silinecek tweet bulunamadi");
    }
    }
}
