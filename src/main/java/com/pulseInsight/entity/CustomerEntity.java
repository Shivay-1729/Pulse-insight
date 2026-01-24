package com.pulseInsight.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "customer")
@Getter
@Setter
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "customer_name")
    private String name;
    @Column(name = "mobile_no")
    private String mobileNo;
    @Column(name = "email")
    private String email;
    @Column(name = "address")
    private String address;
    @Column(name = "location")
    private String location;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "status")
    private String status;
    @Column(name = "login_ip")
    private String loginIp;

    @ManyToMany
    @JoinTable(
            name = "customer_package",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "package_id")

    )
    private List<PackageEntity> packages;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BookingEntity> bookings;


    public CustomerEntity(){}


    public CustomerEntity(String mobileNo,String email,String status,String loginIp){
        this.mobileNo = mobileNo;
        this.status = status;
        this.createdAt = LocalDateTime.now();
        this.email = email;
        this.loginIp = loginIp;
    }


}
