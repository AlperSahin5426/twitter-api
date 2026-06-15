package com.workintech.twitter_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
@Table(name="user",schema = "public")
@JsonIgnoreProperties({"commentList", "likes", "user"})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;


    @NotNull
    @NotBlank
    @Size(min=3,max=20)
    @Column(name="user_name")
    private String userName;


    @NotNull
    @NotBlank
    @Email
    @Column(name="email")
    private String email;

    @NotNull
    @NotBlank
    @Size(min=5,max=100)
    @Column(name="password")
    private String password;

    @OneToMany(cascade = {CascadeType.ALL},mappedBy = "user")
    @JsonIgnore
    private List<Tweet> tweet = new ArrayList<>();

    @OneToMany(cascade = {CascadeType.ALL},mappedBy = "user")
    private List<Comment> comments=new ArrayList<>();

    @OneToMany(cascade = {CascadeType.ALL},mappedBy = "user")
    private List<Like> likes = new ArrayList<>();


}
