
package com.hcl.springdemo.controller;

import com.hcl.springdemo.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    // Create
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        products.add(product);
        return product;
    }

    // Read all
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    // Read by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    // Update
    @PutMapping("/{id}")
    public Product updateProduc(
            @PathVariable int id,
            @RequestBody Product updateProduct) {

        for (Product product : products) {
            if (product.getId() == id) {
                product.setName(updateProduct.getName());
                product.setPrice(updateProduct.getPrice());
                product.setQuantity(updateProduct.getQuantity());
                return product;
            }
        }
        return null;
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable int id) {
        boolean removed = products.removeIf(
                product -> product.getId() == id
        );

        if (removed) {
            return "Product deleted successfully";
        }

        return "Product not found";
    }
}
