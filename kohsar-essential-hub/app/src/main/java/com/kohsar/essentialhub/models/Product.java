package com.kohsar.essentialhub.models;

public class Product {
    private String id;
    private String name;
    private String imageUrl;
    private double price;
    private String vendorId;

    public Product() { }

    public Product(String id, String name, String imageUrl, double price, String vendorId) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.price = price;
        this.vendorId = vendorId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getImageUrl() { return imageUrl; }
    public double getPrice() { return price; }
    public String getVendorId() { return vendorId; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setPrice(double price) { this.price = price; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }
}
