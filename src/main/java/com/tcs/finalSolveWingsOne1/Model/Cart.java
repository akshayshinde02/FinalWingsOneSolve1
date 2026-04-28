package com.tcs.finalSolveWingsOne1.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private  Integer cart_Id;
    private Double totalAmount;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "USERID")
    @JsonIgnore
    private User1 userId;

    @OneToMany(fetch = FetchType.EAGER,mappedBy = "cart",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<CartProduct> cartProduct;

    public Cart(Integer cart_Id, Double totalAmount, User1 userId, List<CartProduct> cartProduct) {
        this.cart_Id = cart_Id;
        this.totalAmount = totalAmount;
        this.userId = userId;
        this.cartProduct = cartProduct;
    }

    public Cart() {
    }

    public Integer getCart_Id() {
        return cart_Id;
    }

    public void setCart_Id(Integer cart_Id) {
        this.cart_Id = cart_Id;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public User1 getUserId() {
        return userId;
    }

    public void setUserId(User1 userId) {
        this.userId = userId;
    }

    public List<CartProduct> getCartProduct() {
        return cartProduct;
    }

    public void setCartProduct(List<CartProduct> cartProduct) {
        this.cartProduct = cartProduct;
    }


    public void updateTotalAmount(Double price) {
        this.totalAmount += price;
    }
}
