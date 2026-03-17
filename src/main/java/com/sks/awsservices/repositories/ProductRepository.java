package com.sks.awsservices.repositories;

import com.sks.awsservices.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
//import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
//import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
//import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {


//    private  DynamoDbEnhancedClient dynamoDbEnhancedClient;

//    private DynamoDbTable<Product> productTable;

//    @Autowired
//    ProductRepository(DynamoDbEnhancedClient client ){
//        this.dynamoDbEnhancedClient=client;
////        we have to change the table name from Product to user
//        productTable = client.table("user", TableSchema.fromBean(Product.class));
//    }

//    public Product save(Product product){
//        this.productTable.putItem(product);
//        return product;
//    }
//
//    public Product findById(Long id){
//        return this.productTable.getItem(
//                r-> r.key(k-> k.partitionValue(id))
//        );
//    }
//
//    public List<Product> findAll(){
//        List<Product> products = new ArrayList<>();
//        productTable.scan().items().forEach(products:: add);
//        return products;
//    }
//
//    public void deleteById(Long id){
//        productTable.deleteItem(r-> r.key(k-> k.partitionValue(id)));
//    }


}
