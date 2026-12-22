package com.example.fitness.entity; 

public class Member extends BaseEntity {
    private final String name, email, phone;
    public Member(String name, String email, String phone) { this.name = name; this.email = email; this.phone = phone; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
