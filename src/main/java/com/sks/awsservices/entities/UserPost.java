package com.sks.awsservices.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

@Data
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class UserPost {
    private String userId;
    private String postTimeStamp;
//    private String name;

    @DynamoDbPartitionKey
    public String getuserId(){
        return userId;
    }

}
