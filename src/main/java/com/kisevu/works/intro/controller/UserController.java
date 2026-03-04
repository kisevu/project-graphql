package com.kisevu.works.intro.controller;

import com.kisevu.works.intro.entity.User;
import com.kisevu.works.intro.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Author: kev.Ameda
 */
@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserRepo userRepo;


    @MutationMapping
    public User createUser(@Argument String username ){
        User user = User.builder()
                .username(username)
                .build();
        return userRepo.save(user);
    }

    @QueryMapping
    public List<User> users(){
        return userRepo.findAll();
    }
}
