package com.tcs.finalSolveWingsOne1.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
//@Table( name ="CARTPRODUCT",uniqueConstraints = @UniqueConstraint(columnNames = { "CARTID", "PRODUCTID" }))
@Table(name = "CARTPRODUCT")
public class CartProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cpId;

    @ManyToOne
    @JoinColumn(name = "CARTID",referencedColumnName = "cart_Id")
    @JsonIgnore
    private Cart cart;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "PRODUCTID",referencedColumnName = "productId")
    private Product product;
    private Integer quantity;


    public CartProduct(Integer cpId, Cart cart, Product product, Integer quantity) {
        this.cpId = cpId;
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
    }

    public CartProduct() {
    }

    public Integer getCpId() {
        return cpId;
    }

    public void setCpId(Integer cpId) {
        this.cpId = cpId;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

}
