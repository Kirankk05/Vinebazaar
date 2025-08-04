package com.vinebazaar.model;

public class CartItem {

    private int productId;
    private String name;
    private String brand;
    private String category; // e.g. fertilizer, pesticide, seed
    private int quantity;
    private double price;

    public CartItem() {}

    public CartItem(int productId, String name, String brand, String category, int quantity, double price) {
        this.productId = productId;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalPrice() {
        return this.price * this.quantity;
    }

    @Override
    public String toString() {
        return "CartItem [productId=" + productId + ", name=" + name + ", brand=" + brand + ", category=" + category
                + ", quantity=" + quantity + ", price=" + price + "]";
    }
}
