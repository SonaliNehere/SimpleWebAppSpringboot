package com.telusko.simpleWebApp.controller;

import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService ps;

    @GetMapping("/products")
    public List<Product> getProducts(){
        return ps.getProducts();
    }

    @GetMapping("/products/{pId}")
    public Product getProductById(@PathVariable int pId){
        return ps.getProductById(pId);
    }

    @PostMapping("/products")
    public  ResponseEntity<String> addProduct(@RequestBody Product p){
        System.out.println(p);
        ps.addproduct(p);
        return ResponseEntity.ok("User created");
    }

    @PutMapping("/products")
    public void updateProductById(@RequestBody Product p){
        System.out.println(p);
        ps.updateproduct(p);
//        return ResponseEntity.ok("User updated");
    }

    @DeleteMapping("/products/{pId}")
    public void deleteProductById(@PathVariable int pId){
         ps.deleteProductById(pId);
    }

}
