package com.example.it210ss14b4.entity;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private int quantity;
    private String status; // PENDING, PAID, EXPIRED

    private LocalDateTime expiredAt;

    // getter/setter
}