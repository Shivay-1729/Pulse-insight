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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id",referencedColumnName = "id")
    private CustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id",referencedColumnName = "id")
    private TestEntity test;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id",referencedColumnName = "id")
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
