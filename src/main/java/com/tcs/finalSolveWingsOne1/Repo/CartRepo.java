package com.tcs.finalSolveWingsOne1.Repo;

import com.tcs.finalSolveWingsOne1.Model.Cart;
import com.tcs.finalSolveWingsOne1.Model.CartProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepo extends JpaRepository<Cart,Integer> {
//    Object findByUser1Username(String username);

    Cart findByUserIdUsername(String username);

//    List<CartProduct> findByProductProductId(Integer productId);
}
