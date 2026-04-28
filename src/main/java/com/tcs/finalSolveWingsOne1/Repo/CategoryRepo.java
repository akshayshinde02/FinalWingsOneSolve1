package com.tcs.finalSolveWingsOne1.Repo;

import com.tcs.finalSolveWingsOne1.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public interface CategoryRepo extends JpaRepository<Category,Integer> {

    Category findByCategoryName(String categoryName);
}
