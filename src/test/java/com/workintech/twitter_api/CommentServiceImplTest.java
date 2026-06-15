package com.workintech.twitter_api;

import com.workintech.twitter_api.entity.Comment;
import com.workintech.twitter_api.entity.Tweet;
import com.workintech.twitter_api.entity.User;
import com.workintech.twitter_api.repository.CommentRepository;
import com.workintech.twitter_api.service.CommentServiceImpl;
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
public class CommentServiceImplTest {

    @Mock
    private CommentRepository commentRepository;

    @InjectMocks
    private CommentServiceImpl commentService;

    private Comment sampleComment;
    private User commentOwner;
    private User tweetOwner;
    private Tweet sampleTweet;

    @BeforeEach
    void setUp() {
        commentOwner = new User();
        commentOwner.setUserName("alper_sahin");

        tweetOwner = new User();
        tweetOwner.setUserName("yunus_hoca");

        sampleTweet = new Tweet();
        sampleTweet.setId(10L);
        sampleTweet.setUser(tweetOwner);

        sampleComment = new Comment();
        sampleComment.setId(1L);
        sampleComment.setContent("Harika bir proje!");
        sampleComment.setUser(commentOwner);
        sampleComment.setTweet(sampleTweet);
    }

    @Test
    void delete_success_whenUserIsCommentOwner() {
        when(commentRepository.findById(1L)).thenReturn(Optional.of(sampleComment));

        assertDoesNotThrow(() -> commentService.delete(1L, "alper_sahin"));

        verify(commentRepository, times(1)).delete(sampleComment);
    }

    @Test
    void delete_success_whenUserIsTweetOwner() {
        when(commentRepository.findById(1L)).thenReturn(Optional.of(sampleComment));

        assertDoesNotThrow(() -> commentService.delete(1L, "yunus_hoca"));

        verify(commentRepository, times(1)).delete(sampleComment);
    }

    @Test
    void delete_shouldThrowException_whenUserIsStranger() {
        when(commentRepository.findById(1L)).thenReturn(Optional.of(sampleComment));

        assertThrows(RuntimeException.class, () -> {
            commentService.delete(1L, "mehmet_demir");
        });

        verify(commentRepository, never()).delete(any());
    }
}