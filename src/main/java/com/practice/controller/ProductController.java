package com.practice.controller;

import com.practice.entity.Product;
import com.practice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("api/v1/product")
public class ProductController {
    private ProductService productService;


    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/create")
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        Product product1 = productService.createProduct(product);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductByid(@PathVariable Long id){
        Optional<Product> opId = productService.findById(id);
        if(opId.isPresent()){
            Product product = opId.get();
            return new ResponseEntity<>(product,HttpStatus.FOUND);


        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/search")
    public ResponseEntity<Product> findByIdAndName(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name
    ){
        Optional<Product> opIdOrName = productService.findByIdOrName(id, name);
        if (opIdOrName.isPresent()){
            Product product = opIdOrName.get();
            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{id}")
    public String deleletById(
            @PathVariable Long id
    ){
        productService.deleteById(id);
        return "Product is deleted";
    }
}
