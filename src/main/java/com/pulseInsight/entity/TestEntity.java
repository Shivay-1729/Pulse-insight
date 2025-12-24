package com.pulseInsight.entity;


import com.pulseInsight.dto.requestModel.RequestTest;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "test")
@Setter
@Getter
public class TestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "test_name")
    private String name;
    @Column(name = "test_description")
    private String desc;
    @Column(name = "test_price")
    private Long price;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "test_status")
    private String status;

    @ManyToMany(mappedBy = "tests")
    private List<PackageEntity> packages;

    @OneToMany(mappedBy = "test")
    private List<BookingEntity> booking;


     public TestEntity(){}

    public TestEntity(RequestTest request) {
        this.name = request.getName ();
        this.desc = request.getDesc ();
        this.price = request.getPrice ();
        this.createdAt = LocalDateTime.now ();
        this.status = request.getStatus ();
    }
}
