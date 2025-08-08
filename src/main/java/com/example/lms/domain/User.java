package com.example.lms.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Arrays;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String fullName;
    @Column(nullable = false)
    private String roles; // CSV: ADMIN,INSTRUCTOR,STUDENT
    @Column(nullable = false)
    private String status; // ACTIVE, SUSPENDED
    private Instant createdAt;
    private Instant updatedAt;

    @PrePersist
    void prePersist(){
        createdAt = Instant.now();
        updatedAt = createdAt;
    }
    @PreUpdate
    void preUpdate(){
        updatedAt = Instant.now();
    }

    public Set<String> roleSet(){
        if (roles == null || roles.isEmpty()) return Set.of();
        return Arrays.stream(roles.split(","))
                .map(String::trim).collect(Collectors.toSet());
    }
    // getters/setters
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public String getFullName() {return fullName;}
    public void setFullName(String fullName) {this.fullName = fullName;}
    public String getRoles() {return roles;}
    public void setRoles(String roles) {this.roles = roles;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public Instant getCreatedAt(){return createdAt;}
    public Instant getUpdatedAt(){return updatedAt;}
}
