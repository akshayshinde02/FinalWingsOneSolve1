package com.tcs.finalSolveWingsOne1.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "ROLES")
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ROLESID")
    private Integer rolesId;

    @Column(name = "ROLE")
    private String role;


    public Roles() {
    }


    public Roles(Integer rolesId, String role) {
        this.rolesId = rolesId;
        this.role = role;
    }

    public Integer getRolesId() {
        return rolesId;
    }

    public void setRolesId(Integer rolesId) {
        this.rolesId = rolesId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

