package com.pm.mcp.model;


public class Product {

    private String productId;
    private String productName;
    private String productDescription;
    private double price;
    private String productManufacturedCountry;

    public Product() {
    }

    public Product(String productId, String productName, String productDescription,double price,String productManufacturedCountry) {
        this.productId = productId;
        this.productName = productName;
        this.productDescription = productDescription;
        this.price = price;
        this.productManufacturedCountry = productManufacturedCountry;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getProductManufacturedCountry() {
        return productManufacturedCountry;
    }

    public void setProductManufacturedCountry(String productManufacturedCountry) {
        this.productManufacturedCountry = productManufacturedCountry;
    }
}
