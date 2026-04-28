package com.tcs.finalSolveWingsOne1.Controller;

import com.tcs.finalSolveWingsOne1.Model.Cart;
import com.tcs.finalSolveWingsOne1.Model.CartProduct;
import com.tcs.finalSolveWingsOne1.Model.Product;
import com.tcs.finalSolveWingsOne1.Model.User1;
import com.tcs.finalSolveWingsOne1.Repo.*;
import com.tcs.finalSolveWingsOne1.Utilities.Utility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth/seller")
@PreAuthorize("hasAuthority('SELLER')")
public class SellerController {

    @Autowired
    User1Repo userRepo;

    @Autowired
    ProductRepo productRepo;

    @GetMapping("/product")
    public ResponseEntity<Object> getAllProducts() {
        String username = Utility.getUserFromContext();
        User1 seller = userRepo.findByUsername(username);
        return ResponseEntity.ok(productRepo.findBySellerUserid(seller.getUserid()));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<Object> getProduct(@PathVariable Integer productId) {
        String username = Utility.getUserFromContext();
        User1 seller = userRepo.findByUsername(username);
        Optional<Product> productOptional = productRepo.findBySellerUseridAndProductId(seller.getUserid(), productId);
        if (productOptional.isPresent()) {
            return ResponseEntity.ok(productOptional.get());

        } else {
            return ResponseEntity.notFound().build();

        }
    }

    @Autowired
    CategoryRepo categoryRepo;

    @PostMapping("/product")
    public ResponseEntity<Object> postProduct(@RequestBody Product product) {
        String username = Utility.getUserFromContext();
        User1 seller = userRepo.findByUsername(username);
        product.setSeller(seller);
        product.setCategory(categoryRepo.findByCategoryName(product.getCategory().getCategoryName()));
        Product product1 = productRepo.save(product);
        return ResponseEntity.created(URI.create("http://localhost:3456/api/auth/seller/product/" + product1.getProductId())).build();


    }


    @Autowired
    CartProductRepo cartProductRepo;

    @Autowired
    CartRepo cartRepo;

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<Product> deleteProduct(@PathVariable Integer productId) {
        String username = Utility.getUserFromContext();
        User1 seller = userRepo.findByUsername(username);
        Product product = productRepo.findById(productId).get();
        if (product.getSeller().getUserid() != seller.getUserid()) {
            return ResponseEntity.notFound().build();
        }

        List<CartProduct> cartProducts = cartProductRepo.findByProductProductId(product.getProductId());

        for (CartProduct cartProduct : cartProducts) {
            Cart cart = cartProduct.getCart();
            cart.updateTotalAmount(-cartProduct.getQuantity() * product.getPrice());
            cartRepo.save(cart);
            cartProductRepo.delete(cartProduct);
        }

        productRepo.deleteById(productId);
        return ResponseEntity.ok().build();
    }




    @PutMapping("/product")
    public ResponseEntity<Object> putProduct(@RequestBody Product product) {
        String username = Utility.getUserFromContext();
        User1 seller = userRepo.findByUsername(username);

        Optional<Product> oldProductOptional = productRepo.findById(product.getProductId());
        if (!oldProductOptional.isPresent() || oldProductOptional.get().getSeller().getUserid() != seller.getUserid()) {
            return ResponseEntity.notFound().build();
        }
        Product oldProduct = oldProductOptional.get();
        if (product.getPrice() != oldProduct.getPrice()) {
            double priceDiff = product.getPrice() - oldProduct.getPrice();
            List<CartProduct> cartProducts = cartProductRepo.findByProductProductId(product.getProductId());
            for (CartProduct cartProduct : cartProducts) {
                Cart cart = cartProduct.getCart();
                cart.updateTotalAmount(priceDiff * cartProduct.getQuantity());
                cartRepo.save(cart);
            }
        }

        oldProduct.setPrice(product.getPrice());
        oldProduct.setProductName(product.getProductName());
        oldProduct.setCategory(categoryRepo.findByCategoryName(product.getCategory().getCategoryName()));
        productRepo.save(oldProduct);
        return ResponseEntity.ok().build();
    }







}
