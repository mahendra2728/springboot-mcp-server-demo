package com.pm.mcp.service;

import com.pm.mcp.model.Product;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ProductService {

    private List<Product> productList = new ArrayList<>();

    @PostConstruct
    public void initializeProducts(){
        productList.add(new Product("P001", "Wireless Headphones", "High-quality Bluetooth headphones with noise cancellation.", 150.99, "USA"));
        productList.add(new Product("P002", "Smartphone", "Latest model with 5G and 128GB storage.", 799.99, "India"));
        productList.add(new Product("P003", "Laptop", "Lightweight and powerful laptop with an Intel Core i7 processor.", 1200.00, "China"));
        productList.add(new Product("P004", "Smartwatch", "Wearable tech with heart rate monitor and GPS.", 199.99, "Germany"));
        productList.add(new Product("P005", "Bluetooth Speaker", "Portable Bluetooth speaker with high-quality sound.", 49.99, "USA"));
        productList.add(new Product("P006", "4K Television", "Ultra high-definition television with smart capabilities.", 599.99, "Japan"));
        productList.add(new Product("P007", "Gaming Console", "Next-gen gaming console with exclusive titles.", 499.99, "USA"));
        productList.add(new Product("P008", "Tablet", "Lightweight tablet with 10-inch screen and 64GB storage.", 249.99, "China"));
        productList.add(new Product("P009", "Electric Scooter", "Eco-friendly electric scooter with a 20-mile range.", 399.99, "China"));
        productList.add(new Product("P010", "Digital Camera", "High-resolution digital camera with 4K video recording.", 499.99, "Japan"));
        productList.add(new Product("P011", "Noise-Cancelling Headphones", "Over-ear headphones with active noise cancellation.", 179.99, "USA"));
        productList.add(new Product("P012", "Fitness Tracker", "Wearable fitness tracker with sleep tracking and steps counter.", 99.99, "India"));
        productList.add(new Product("P013", "Portable Charger", "Compact portable charger with 10,000mAh capacity.", 29.99, "China"));
        productList.add(new Product("P014", "Electric Kettle", "Fast boiling electric kettle with stainless steel finish.", 39.99, "Germany"));
        productList.add(new Product("P015", "Coffee Maker", "Brew your favorite coffee with programmable settings.", 89.99, "USA"));
        productList.add(new Product("P016", "Gaming Mouse", "Ergonomic gaming mouse with customizable buttons.", 59.99, "Taiwan"));
        productList.add(new Product("P017", "Keyboard", "Mechanical keyboard with RGB lighting.", 99.99, "USA"));
        productList.add(new Product("P018", "Washing Machine", "Front-load washing machine with energy-saving features.", 799.99, "India"));
        productList.add(new Product("P019", "Refrigerator", "Energy-efficient refrigerator with smart features.", 1199.99, "USA"));
        productList.add(new Product("P020", "Blender", "High-power blender for smoothies and soups.", 79.99, "China"));
    }

    @Tool(name = "fetchAllProducts", description = "Get all the products list" )
    public List<Product> fetchAllProducts(){
        return productList;
    }

    @Tool(name = "fetchProductByAlphates", description = "Get the products list based on productName")
    public List<Product> fetchProductsByAlphabets(String productName){
        return productList.stream().filter(product -> product.getProductName().toLowerCase().startsWith(productName.toLowerCase()))
                .toList();
    }

    @Tool(name = "fetchProductsByCountry", description = "Get products list by manufactured country")
    public List<Product> fetchProductByCountry(String country){
        return productList.stream().filter(product -> product.getProductManufacturedCountry().equalsIgnoreCase(country))
                .toList();
    }

    @Tool(name = "fetchProductByPrice", description = "Get products list with price greater than price")
    public List<Product> fetchProductsWithHighestPrice(double price){
        return productList.stream().filter(product -> product.getPrice()>=price).toList();
    }

    @Tool(name = "addProduct",description = " add product into productList ")
    public Product addProduct(Product product){
        productList.add(product);
        return product;
    }

    @Tool(name = "deleteProduct", description = " delete product from product list based on productId or productName")
    public String deleteProduct(String productId,String productName){
        List<Product> list = productList.stream()
                .filter(product -> !product.getProductId().equalsIgnoreCase(productId) ||
                        !product.getProductName().equalsIgnoreCase(productName))
                .toList();
        productList.clear();
        productList.addAll(list);
        return "product with Id "+productId+" deleted successfully";
    }
}
