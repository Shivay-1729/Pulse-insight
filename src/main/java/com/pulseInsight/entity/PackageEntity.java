package com.pulseInsight.entity;


import com.pulseInsight.dto.requestModel.RequestPackage;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "package")
@Getter
@Setter
public class PackageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "package_parameter")
    private Integer parameter;
    @Column(name = "package_name")
    private String name;
    @Column(name = "package_price")
    private Long price;
    @Column(name = "package_description")
    private String desc;
    @Column(name = "package_status")
    private String status;

    @OneToMany(mappedBy = "aPackage")
    private List<BookingEntity> bookingEntities;

    @ManyToMany
    @JoinTable(
            name = "package_test",
            joinColumns = @JoinColumn(name = "package_id"),
            inverseJoinColumns = @JoinColumn(name = "test_id")
    )
    private List<TestEntity> tests;

    @ManyToMany(mappedBy = "packages")
    private List<CustomerEntity> customers;
    public PackageEntity(){}

    public PackageEntity(RequestPackage request) {
        this.parameter = request.getParameter ();
        this.name = request.getName ();
        this.price = request.getPrice ();
        this.desc = request.getDesc ();
        this.status = request.getStatus();
    }
}
