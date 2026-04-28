package com.tcs.finalSolveWingsOne1.Repo;

import com.tcs.finalSolveWingsOne1.Model.CartProduct;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartProductRepo extends JpaRepository<CartProduct , Integer> {
//    @Transactional
//    void deleteByCartUserUserIdAndProductProductId(Integer userid, Integer productId);
    @Transactional
    void deleteByCartUserIdUseridAndProductProductId(Integer userid, Integer productId);

    Optional<CartProduct> findByCartUserIdUseridAndProductProductId(Integer userid, Integer productId);

    List<CartProduct> findByProductProductId(Integer productId);

//    @Transactional
//    void deleteByCartUserIdUserid(Integer userid);
}
