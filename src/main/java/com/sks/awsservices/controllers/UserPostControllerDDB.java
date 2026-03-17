package com.sks.awsservices.controllers;

import com.sks.awsservices.entities.UserPost;
import com.sks.awsservices.services.UserPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usersPost")
public class UserPostControllerDDB {

    @Autowired
    private UserPostService usersPostService;

    @GetMapping("/{id}")
    public List<UserPost> getUserPostsByUserId(@PathVariable("id") String id){
        return this.usersPostService.usersPostById(id);
    }

}
