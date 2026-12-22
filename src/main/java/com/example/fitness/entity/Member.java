package com.example.fitness.entity; 

import jakarta.persistence.*;
@Entity @Table(name = "members")
public class Member extends BaseEntity {
    private String name, phone;
    @Column(unique = true, nullable = false)
    private String email;
    protected Member() {}
    public Member(String name, String email, String phone) { this.name = name; this.email = email; this.phone = phone; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
