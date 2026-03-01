package com.sks.awsservices.controllers;

import com.sks.awsservices.entities.Product;
import com.sks.awsservices.services.ProductServicce;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductControllerDDB {

    private ProductServicce productServicce;

    @PostMapping
    public Product createProduct(@RequestBody Product product){
        return this.productServicce.createProduct(product);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable("id") long id){
        return this.productServicce.findById(id);
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return this.productServicce.getAllProducts();
    }

    @PutMapping
    public Product updateProduct(@RequestBody Product product){
        return this.productServicce.updateProduct(product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        this.productServicce.deleteProduct(id);
    }


}
