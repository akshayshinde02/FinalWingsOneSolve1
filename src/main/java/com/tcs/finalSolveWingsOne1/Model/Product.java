package com.tcs.finalSolveWingsOne1.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Product {


    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "PRODUCT_ID")
    private Integer productId;
    private String productName;
    private Double price;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "SELLERID",referencedColumnName = "USERID")
    @JsonIgnore
    private User1 seller;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CATEGORYID",referencedColumnName = "CATEGORYID")
    private Category category;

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

    public User1 getSeller() {
        return seller;
    }

    public void setSeller(User1 seller) {
        this.seller = seller;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Product(Integer productId, String productName, Double price, User1 seller, Category category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.seller = seller;
        this.category = category;
    }
    public Product(String productName, Double price, User1 seller, Category category) {
        this.productName = productName;
        this.price = price;
        this.seller = seller;
        this.category = category;
    }

    public Product() {
    }
}
