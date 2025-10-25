package com.rahul.demo.controller;

import com.rahul.demo.Model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")  // base URL
public class ProductController {

    private List<Product> products = new ArrayList<>();
    //http://localhost:8080/products/add?id=1&name=Laptop&price=55000
    // 1️⃣ Add product
    @PostMapping("/add")
    public String addProduct(@RequestParam int id,
                             @RequestParam String name,
                             @RequestParam double price) {
        products.add(new Product(id, name, price));
        return "Product added successfully!";
    }
    //http://localhost:8080/products/all
    // 2️⃣ Get all products
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return products;
    }

    // 3️⃣ Get single product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null; // or throw error
    }


    @PutMapping("/update/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestParam String name,
                                @RequestParam double price) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(name);
                p.setPrice(price);
                return "Product updated successfully!";
            }
        }
        return "Product not found!";
    }



    @PatchMapping("/updatePrice/{id}")
    public String updateProductPrice(@PathVariable int id, @RequestParam double price) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setPrice(price);
                return "Price updated successfully!";
            }
        }
        return "Product not found!";
    }



    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                return "Product deleted successfully!";
            }
        }
        return "Product not found!";
    }


}
