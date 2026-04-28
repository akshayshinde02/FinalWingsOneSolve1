package com.tcs.finalSolveWingsOne1.Repo;

import com.tcs.finalSolveWingsOne1.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {


    List<Product> findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(String keyword, String keyword1);

    Object findBySellerUserid(Integer userid);

    Optional<Product> findBySellerUseridAndProductId(Integer userid, Integer productId);

// findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(String keyword, String keyword1);
}
