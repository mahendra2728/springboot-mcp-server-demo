package com.pm.mcp.rest;

import com.pm.mcp.model.Product;
import com.pm.mcp.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

import static org.springframework.http.ResponseEntity.notFound;

@RestController
@RequestMapping("/v1/products")
public class ProductRestController {

    private final ProductService productService;

    public ProductRestController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> fetchAllProducts(){
        return ResponseEntity.ok(productService.fetchAllProducts());
    }

    @GetMapping("/{country}")
    public ResponseEntity<Object> fetchProductsByCountry(@PathVariable String country){
        List<Product> products = productService.fetchProductByCountry(country);
        if (Objects.nonNull(products)){
            return ResponseEntity.ok(products);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/price/{price}")
    public ResponseEntity<List<Product>> fetchProductsByPrice(@PathVariable double price){
        List<Product> products = productService.fetchProductsWithHighestPrice(price);
        if (Objects.nonNull(products)){
            return ResponseEntity.ok(products);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Product product){
        Product result = productService.addProduct(product);
        if (Objects.nonNull(result)){
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{productId}/productName")
    public ResponseEntity<?> deleteProductById(@PathVariable String productId, @PathVariable String productName){
        String product = productService.deleteProduct(productId, productName);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }
}
