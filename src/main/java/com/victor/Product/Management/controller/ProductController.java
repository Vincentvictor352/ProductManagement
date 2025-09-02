package com.victor.Product.Management.controller;

import com.victor.Product.Management.entity.Product;
import com.victor.Product.Management.repository.ProductRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ProductController {

  private   final ProductRepo productRepo;

    public ProductController(ProductRepo productRepo){

        this.productRepo = productRepo;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product){

        return productRepo.save(product);
    }

    @GetMapping
    public List<Product> getAllProduct(){
        return productRepo.findAll();
    }

    @GetMapping("/{Id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long Id){
        return productRepo .findById(Id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{Id}")
    public ResponseEntity<Product> updateId(@PathVariable Long Id, @RequestBody Product updatedProduct){
        return productRepo .findById(Id).map(product ->{
            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            product.setDescription(updatedProduct.getDescription());
            return ResponseEntity.ok(productRepo.save(product));

        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long Id){

        return productRepo.findById(Id).map(product -> {
            productRepo.delete(product);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
