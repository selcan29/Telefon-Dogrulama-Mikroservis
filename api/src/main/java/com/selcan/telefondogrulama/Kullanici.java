package com.selcan.telefondogrulama;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
public class Kullanici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private LocalDateTime createdAt;

    public Kullanici() {
        this.createdAt = LocalDateTime.now();
    }

    public Kullanici(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    // Bunu en alta, son parantezden önce ekle:
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}