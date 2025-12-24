package com.pulseInsight.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Random;

@Entity
@Table(name = "booking")
@Setter
@Getter
@NoArgsConstructor
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "booking_number")
    private String bookingNumber;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    @ManyToOne
    @JoinColumn(name = "test_id")
    private TestEntity test;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private PackageEntity aPackage;


    public BookingEntity(PackageEntity packageEntity,CustomerEntity customerEntity) {
        Random random = new Random ();
        this.bookingNumber = String.valueOf (random.nextInt(900000)+100000);
        this.aPackage = packageEntity;
        this.customer = customerEntity;
    }

    public BookingEntity(TestEntity testEntity,CustomerEntity customerEntity) {
        Random random = new Random ();
        this.bookingNumber = String.valueOf (random.nextInt(900000)+100000);
        this.test = testEntity;
        this.customer = customerEntity;
    }
}
