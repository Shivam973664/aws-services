package com.sks.awsservices.services;

import com.sks.awsservices.entities.UserPost;
import com.sks.awsservices.repositories.UserPostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserPostService {
    UserPostRepository userPostRepository;

    public UserPostService(UserPostRepository userPostRepositoru){
        this.userPostRepository= userPostRepositoru;
    }

    public List<UserPost> usersPostById(String id){
        return this.userPostRepository.getUserByPost(id);
    }
}
