package com.parv.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "hr_name", length = 100)
    private String hrName;

    @Column(length = 15)
    private String phone;

    @Column(length = 100)
    private String location;

    @Column(length = 20)
    private String status = "PENDING";
}
