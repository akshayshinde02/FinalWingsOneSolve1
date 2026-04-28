package com.tcs.finalSolveWingsOne1.Repo;

import com.tcs.finalSolveWingsOne1.Model.User1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface User1Repo extends JpaRepository<User1,Integer> {

    User1 findByUsername(String username);
}
