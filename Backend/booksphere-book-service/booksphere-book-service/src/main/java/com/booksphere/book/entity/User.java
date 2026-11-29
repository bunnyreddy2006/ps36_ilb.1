package com.booksphere.book.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String username;

    private String role; // "USER" or "ADMIN"

    private String membershipDate;

    private int activeBorrows;

    private double totalFines;

    private String status; // "ACTIVE", "INACTIVE"

    public User() {
    }

    public User(String name, String email, String username, String role, String membershipDate, int activeBorrows, double totalFines, String status) {
        this.name = name;
        this.email = email;
        this.username = username;
        this.role = role;
        this.membershipDate = membershipDate;
        this.activeBorrows = activeBorrows;
        this.totalFines = totalFines;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(String membershipDate) {
        this.membershipDate = membershipDate;
    }

    public int getActiveBorrows() {
        return activeBorrows;
    }

    public void setActiveBorrows(int activeBorrows) {
        this.activeBorrows = activeBorrows;
    }

    public double getTotalFines() {
        return totalFines;
    }

    public void setTotalFines(double totalFines) {
        this.totalFines = totalFines;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

