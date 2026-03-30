package com.example.lebaongoc2092J2EE.model;

import java.io.Serializable;

public class CartItem implements Serializable {
    private Integer productId;
    private String productName;
    private Double price;
    private Integer quantity;
    private String image;

    public CartItem() {
    }

    public CartItem(Integer productId, String productName, Double price, Integer quantity, String image) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.image = image;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Double getTotalPrice() {
        return this.price * this.quantity;
    }
}
