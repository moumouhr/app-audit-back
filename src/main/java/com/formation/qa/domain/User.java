package com.formation.qa.domain;

import jakarta.persistence.*;
import lombok.Setter;

@Setter
@Entity
@Table(name = "users", uniqueConstraints = {@UniqueConstraint(columnNames = "username")})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 64)
    private String username;
    @Column(nullable = false, length = 120)
    private String password; // BCrypt
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private UserRole role = UserRole.USER;

    public Long getId(){return id;}
    public String getUsername(){return username;}

    public String getPassword(){return password;}

    public UserRole getRole(){return role;}
}
