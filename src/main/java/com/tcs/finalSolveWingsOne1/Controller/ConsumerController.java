package com.tcs.finalSolveWingsOne1.Controller;

import com.tcs.finalSolveWingsOne1.ErrorBean.CustomException;
import com.tcs.finalSolveWingsOne1.Model.*;
import com.tcs.finalSolveWingsOne1.Repo.CartProductRepo;
import com.tcs.finalSolveWingsOne1.Repo.CartRepo;
import com.tcs.finalSolveWingsOne1.Repo.CategoryRepo;
import com.tcs.finalSolveWingsOne1.Repo.ProductRepo;
import com.tcs.finalSolveWingsOne1.Utilities.Utility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth/consumer")
@PreAuthorize("hasAuthority('CONSUMER')")
public class ConsumerController {

    @Autowired
    CartRepo cartRepo;

    @GetMapping("/cart")
    public ResponseEntity<Object> getCart() {
        String username = Utility.getUserFromContext();
        return ResponseEntity.ok(cartRepo.findByUserIdUsername(username));
    }


    @Autowired
    CartProductRepo cartProductRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    CategoryRepo categoryRepo;

    @PostMapping("/cart")

    public ResponseEntity<Object> postCart(@RequestBody Product product) {


        String username = Utility.getUserFromContext();
        Cart cart = cartRepo.findByUserIdUsername(username);
        List<CartProduct> cartProducts = cart.getCartProduct();

        long count = cartProducts.stream().filter(cartProduct -> cartProduct.getProduct().getProductId() == product.getProductId()).count();
        if (count != 0) {
            throw new CustomException(HttpStatus.CONFLICT, "product already exist");
        }
//        Product product1 = new Product(product.getProductName(), product.getPrice(), product.getSeller(), product.getCategory());
  //beacue productid is manually added

        CartProduct cartProduct = new CartProduct();

        cartProduct.setCart(cart);
        cartProduct.setProduct(product);
        cartProduct.setQuantity(1);
        cartProductRepo.save(cartProduct);


        cart.updateTotalAmount(product.getPrice());
        cartProducts.add(cartProduct);
        cart.setCartProduct(cartProducts);
        cartRepo.save(cart);

        return ResponseEntity.ok().build();
    }


    @DeleteMapping("/cart")

    public ResponseEntity<Object> deleteCart(@RequestBody Product product) {
        String username = Utility.getUserFromContext();
        Cart cart = cartRepo.findByUserIdUsername(username);

        List<CartProduct> cartProducts = cart.getCartProduct();

        CartProduct cartProductReq = null;

        for (CartProduct cartProduct : cartProducts) {
            if (cartProduct.getProduct().getProductId() == product.getProductId()) {
                cartProductReq = cartProduct;
                break;
            }
        }
        if(cartProductReq==null)
        {
            throw new CustomException(HttpStatus.BAD_REQUEST,"No Product Found");
        }

//        cart.setCartProduct(cartProducts);
        cart.updateTotalAmount(-cartProductReq.getQuantity()*product.getPrice());

        cartProducts.remove(cartProductReq);

        cartRepo.save(cart);
        System.out.println(cart.getCart_Id());
        return ResponseEntity.ok().build();

    }



    @PutMapping("/cart")
    public ResponseEntity<Object> putCart(@RequestBody CartProduct cartProduct)
    {
        String username = Utility.getUserFromContext();
        Cart cart = cartRepo.findByUserIdUsername(username);
        List<CartProduct> cartProducts = cart.getCartProduct();
        Optional<CartProduct> productOptional = cartProductRepo.findByCartUserIdUseridAndProductProductId(cart.getUserId().getUserid(), cartProduct.getProduct().getProductId());

        if(productOptional.isPresent()){
            CartProduct cartProductOld = productOptional.get();
            double priceDiff=(cartProduct.getQuantity()-cartProductOld.getQuantity())*cartProductOld.getProduct().getPrice();
            cartProductOld.setQuantity(cartProduct.getQuantity());
            cartProductRepo.save(cartProductOld);

            cart.updateTotalAmount(priceDiff);
            cartRepo.save(cart);

        }else{

            cartProduct.setCart(cart);
            cartProductRepo.save(cartProduct);
            cartProducts.add(cartProduct);
            cart.updateTotalAmount(cartProduct.getQuantity()*cartProduct.getProduct().getPrice());

            cart.setCartProduct(cartProducts);
            cartRepo.save(cart);
        }

        if(cartProduct.getQuantity()==0){
            deleteCart(cartProduct.getProduct());
        }
        return ResponseEntity.ok().build();






    }




}
