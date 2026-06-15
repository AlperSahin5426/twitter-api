package com.workintech.twitter_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name="tweet",schema = "public")
public class Tweet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NotNull
    @NotBlank
    @Size(min=1,max = 258)
    private String content;

    @ManyToOne(cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
    @JoinColumn(name="user_id")
    @JsonIgnoreProperties({"tweets", "comments", "password", "retweets"})
    private User user;

    @OneToMany(cascade = {CascadeType.ALL},mappedBy = "tweet")
    @JsonIgnoreProperties({"tweet"})
    private List<Comment> commentList = new ArrayList<>();

    @OneToMany(cascade = {CascadeType.ALL},mappedBy = "tweet")
    @JsonIgnoreProperties({"tweet"})
    private List<Like> likes = new ArrayList<>();

    @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "tweet", orphanRemoval = true)
    @JsonIgnoreProperties({"tweet"})
    private List<Retweet> retweetList = new ArrayList<>();
}
