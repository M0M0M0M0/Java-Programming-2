package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "National")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class National {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NationalId")
    private Long nationalId;
    @Column(name = "NationalName")
    private String nationalName;
}