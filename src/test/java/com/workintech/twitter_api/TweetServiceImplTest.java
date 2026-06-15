package com.workintech.twitter_api;

import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.repository.TweetRepository;
import com.workintech.twitter_api.service.TweetServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TweetServiceImplTest {

    @Mock
    private TweetRepository tweetRepository;

    @InjectMocks
    private TweetServiceImpl tweetService;

    private Tweet sampleTweet;

    @BeforeEach
    void setUp() {
        sampleTweet = new Tweet();
        sampleTweet.setId(1L);
        sampleTweet.setContent("Test Tweet İçeriği");
    }

    @Test
    void findById_success() {

        when(tweetRepository.findById(1L)).thenReturn(Optional.of(sampleTweet));

        Tweet foundTweet = tweetService.findById(1L);

        assertNotNull(foundTweet);
        assertEquals("Test Tweet İçeriği", foundTweet.getContent());
        assertEquals(1L, foundTweet.getId());

        verify(tweetRepository, times(1)).findById(1L);
    }
    @Test
    void delete_success() {
        com.workintech.twitter_api.entity.User user = new com.workintech.twitter_api.entity.User();
        user.setUserName("alper_sahin");
        sampleTweet.setUser(user);

        when(tweetRepository.findById(1L)).thenReturn(Optional.of(sampleTweet));

        assertDoesNotThrow(() -> tweetService.delete(1L, "alper_sahin"));

        verify(tweetRepository, times(1)).delete(sampleTweet);
    }

    @Test
    void delete_shouldThrowException_whenUserIsNotOwner() {
        com.workintech.twitter_api.entity.User user = new com.workintech.twitter_api.entity.User();
        user.setUserName("alper_sahin");
        sampleTweet.setUser(user);

        when(tweetRepository.findById(1L)).thenReturn(Optional.of(sampleTweet));

        assertThrows(RuntimeException.class, () -> {
            tweetService.delete(1L, "yunus_hoca");
        });

        verify(tweetRepository, never()).delete(any());
    }
}