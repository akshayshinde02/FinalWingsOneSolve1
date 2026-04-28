package com.tcs.finalSolveWingsOne1.Model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "USER1")
public class User1 implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USERID")
    private Integer userid;

    @Column(name = "USERNAME")
    private String username;

    @Column(name = "PASSWORD")
    private String password;

   @ElementCollection(targetClass = Roles.class,fetch = FetchType.EAGER)
   @CollectionTable(name = "USERROLE",joinColumns = @JoinColumn(name ="USERID"))
    private Set<Roles> roles;


    public User1() {
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles.stream().map(roles->new RoleGrantedAuthority(roles.getRole())).collect(Collectors.toList());


    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Roles> getRoles() {
        return roles;
    }

    public void setRoles(Set<Roles> roles) {
        this.roles = roles;
    }

    public User1(Integer userid, String username, String password, Set<Roles> roles) {
        this.userid = userid;
        this.username = username;
        this.password = password;
        this.roles = roles;
    }
}
