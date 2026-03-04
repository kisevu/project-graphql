package com.kisevu.works.intro.controller;

import com.kisevu.works.intro.entity.Message;
import com.kisevu.works.intro.entity.User;
import com.kisevu.works.intro.repo.MessageRepo;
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
public class MessageController {
    private final MessageRepo messageRepo;
    private final UserRepo userRepo;


    @QueryMapping
    public List<Message> messages(){
        return messageRepo.findAll();
    }

    @QueryMapping
    public Message messageById(@Argument Long id){
        return messageRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Message with id "+ id +" not found."));
    }

    @MutationMapping
    public Message createMessage(@Argument String content, @Argument Long userId){
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException(" User with id " + userId + " not found."));
        Message message = Message.builder()
                .content(content)
                .user(user)
                .build();
        return messageRepo.save(message);
    }


}
