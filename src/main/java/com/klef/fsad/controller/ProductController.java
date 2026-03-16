package com.klef.fsad.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.entity.Product;
import com.klef.fsad.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){
        return repo.save(product);
    }

    // Search products by category
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category){
        return repo.findByCategory(category);
    }

    // Filter products by price range
    @GetMapping("/filter")
    public List<Product> getProductsByPriceRange(@RequestParam double min,
                                                 @RequestParam double max){
        return repo.findByPriceBetween(min,max);
    }

    // Sort products by price
    @GetMapping("/sorted")
    public List<Product> getSortedProducts(){
        return repo.getProductsSortedByPrice();
    }

    // Fetch expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price){
        return repo.getExpensiveProducts(price);
    }

}