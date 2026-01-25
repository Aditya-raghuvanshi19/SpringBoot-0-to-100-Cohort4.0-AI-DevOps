package com.week3.hospitalManagementSystem.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 100)
    private String name;

    //* unidirectional mapping no mapping in Doctor
    @OneToOne
    @JoinColumn(nullable = false)
    private Doctor headDoctor;

    //* unidirectional mapping no mapping in Doctor
    @ManyToMany
    private Set<Doctor> doctors = new HashSet<>();

}
