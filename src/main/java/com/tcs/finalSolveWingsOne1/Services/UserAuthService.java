package com.tcs.finalSolveWingsOne1.Services;

import com.tcs.finalSolveWingsOne1.Model.RoleGrantedAuthority;
import com.tcs.finalSolveWingsOne1.Model.User1;
import com.tcs.finalSolveWingsOne1.Repo.User1Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class UserAuthService  implements UserDetailsService {

    @Autowired
    User1Repo user1Repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User1 user1=user1Repo.findByUsername(username);

        System.out.println(user1.getUsername());

        if(user1==null)
        {
            throw  new UsernameNotFoundException("Invalid username please try with correct username");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPass = encoder.encode(user1.getPassword());



        user1.setPassword(encodedPass);
        return user1;
    }

}
