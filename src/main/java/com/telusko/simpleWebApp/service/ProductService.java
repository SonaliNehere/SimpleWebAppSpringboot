package com.telusko.simpleWebApp.service;

import com.telusko.simpleWebApp.Exceptions.DuplicateResourceException;
import com.telusko.simpleWebApp.Exceptions.InvalidRequestException;
import com.telusko.simpleWebApp.Exceptions.ProductNotFoundException;
import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@Component
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101, "Iphone", 50000),
//            new Product(102, "Canon Camera", 70000),
//            new Product(103, "Shure Mic", 10000)
//    ));

    public List<Product> getProducts(){
//        return products;
        return repo.findAll();
    }

    public Product getProductById(int pId) {
//        return products.stream().filter(p -> p.getProdId() == pId).findFirst().orElse(new Product(pId, "No Item", 0));
        return repo.findById(pId)
//                .orElse(new Product());
//                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + pId)); // - custom exception
              .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")); //- inbuilt exception

    }

    public void addproduct(Product p){
//        products.add(p);

        if (repo.findById(p.getProdId()).isPresent()) {
            throw new DuplicateResourceException("Prod id already registered");
        }
        if (p.getProdName() == null || p.getProdName().isBlank()) {
            throw new InvalidRequestException("Name is required");
        }

       repo.save(p);
    }

    public void updateproduct(Product p){
//        int index = 0;
//        for(int i=0; i<products.size(); i++){
//            if(p.getProdId() == products.get(i).getProdId()){
//                index = i;
//            }
//        }
//        products.set(index, p);

        if (!repo.findById(p.getProdId()).isPresent()) {
            throw new DuplicateResourceException("Prod id not registered");
        }
        if (p.getProdName() == null || p.getProdName().isBlank()) {
            throw new InvalidRequestException("Name is required");
        }

        repo.save(p);
    }

    public void deleteProductById(int pId) {
//        int index = 0;
//        for(int i=0; i<products.size(); i++){
//            if(pId == products.get(i).getProdId()){
//                index = i;
//            }
//        }
//        products.remove(index);
        repo.deleteById(pId);
    }

}
