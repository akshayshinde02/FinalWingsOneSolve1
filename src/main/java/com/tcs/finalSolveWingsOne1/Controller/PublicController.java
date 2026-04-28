package com.tcs.finalSolveWingsOne1.Controller;

import com.tcs.finalSolveWingsOne1.ErrorBean.CustomException;
import com.tcs.finalSolveWingsOne1.JwtConfig.JwtUtil;
import com.tcs.finalSolveWingsOne1.Model.Product;
import com.tcs.finalSolveWingsOne1.Model.User1;
import com.tcs.finalSolveWingsOne1.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @Autowired
    ProductRepo productRepo;


    @GetMapping("/welcome")
    public ResponseEntity<String> getWelcomeMsg() {
        return ResponseEntity.ok("Message From Public Controller");
    }

    @GetMapping("/product/search")
    public List<Product> getProduct(@RequestParam String keyword) {

        if (keyword.length() == 0 || keyword == null || keyword.isEmpty()) {

//            System.out.println;
            throw new CustomException(HttpStatus.BAD_REQUEST, "Invalid Keyword");

        }
        System.out.println(keyword.length());


        List<Product> productList = productRepo.findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(keyword, keyword);
        return productList;


    }

    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtUtil jwtUtility;

    @PostMapping("/login")
    public ResponseEntity<Object> getLoginDetails(@RequestBody User1 user11) throws Exception {


        if (user11.getUsername() == null && user11.getPassword() == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "UserName or Password Incorrect");


        }
        try {


            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user11.getUsername(), user11.getPassword()));
            String token = jwtUtility.generateKey(user11.getUsername());

            return ResponseEntity.ok(token);


        } catch (BadCredentialsException | UsernameNotFoundException e) {
            throw new CustomException(HttpStatus.UNAUTHORIZED, "Badcredential");

        }


    }

}
