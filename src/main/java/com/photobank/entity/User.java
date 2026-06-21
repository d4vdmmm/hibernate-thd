package com.photobank.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity(name = "AppUser")
@Table(name = "\"User\"")
@Check(constraints = "role in ('photographer', 'customer', 'admin')")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 30)
    private String role;

    @Column(name = "payment_details", columnDefinition = "TEXT")
    private String paymentDetails;

    @Column(name = "registration_date", nullable = false)
    private LocalDateTime registrationDate = LocalDateTime.now();

    protected User() {}

    public User(String name, String role, String paymentDetails) {
        this.name = name;
        this.role = role;
        this.paymentDetails = paymentDetails;
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getPaymentDetails() { return paymentDetails; }
    public void setPaymentDetails(String paymentDetails) { this.paymentDetails = paymentDetails; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() { return Objects.hashCode(userId); }

    @Override
    public String toString() {
        return "Пользователь{" +
                "id=" + userId +
                ", имя='" + name + '\'' +
                ", роль='" + role + '\'' +
                ", платежныеДанные='" + paymentDetails + '\'' +
                ", датаРегистрации=" + registrationDate +
                '}';
    }
}
