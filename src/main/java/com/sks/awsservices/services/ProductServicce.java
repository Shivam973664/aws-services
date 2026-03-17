package com.sks.awsservices.services;

import com.sks.awsservices.entities.Product;
import com.sks.awsservices.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServicce {

    private ProductRepository productRepository;

    @Autowired
    ProductServicce(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public Product createProduct(Product product){
//        return this.productRepository.save(product);
        return null;
    }

    public List<Product> getAllProducts(){
//        return this.productRepository.findAll();
        return null;
    }

    public Product updateProduct(Product product){
//        return this.productRepository.save(product);
        return null;
    }

    public void deleteProduct(Long id){
//        this.productRepository.deleteById(id);

    }

    public Product findById(Long id){
//        return this.productRepository.findById(id);
        return null;
    }


}

