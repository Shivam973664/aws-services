package com.sks.awsservices.repositories;

import com.sks.awsservices.entities.UserPost;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.PageIterable;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryEnhancedRequest;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class UserPostRepository {

    private final DynamoDbTable<UserPost> userPostTable;

    public UserPostRepository(DynamoDbEnhancedClient dynamoDbEnhancedClient){
        this.userPostTable = dynamoDbEnhancedClient.table("UserPost",
                TableSchema.fromBean(UserPost.class));
    }

    //for creating an item
    public List<UserPost> getUserByPost(String userId ){
       //first create QueryConditional instance to return matching userid
//        QueryConditional keyEqual = QueryConditional.keyEqualTo(b-> b.partitionValue("userId"));
//        QueryEnhancedRequest tableQuery = QueryEnhancedRequest.builder()
//                .queryConditional(keyEqual)
//                .build();
//        PageIterable<UserPost> pagedRequest =userPostTable.query(tableQuery);
//        List<UserPost> usersList = pagedRequest.stream().map(a-> a.items()).flatMap(a-> a.stream()).collect(Collectors.toList());

        List<UserPost> userPosts = new ArrayList<>();
//        UserPost userPost = this.userPostTable.getItem(Key.builder()
//                .partitionValue("1")
//                .sortValue("2024-01-01")
//                .build());
//        userPosts.add(userPost);
        Iterator<UserPost> results = this.userPostTable.query(r -> r
                .queryConditional(
                        QueryConditional.keyEqualTo(
                                Key.builder().partitionValue(userId).build()
                        )
                )
        ).items().iterator();
        while(results.hasNext()){
            userPosts.add(results.next());
        }
        return userPosts;
    }
}
