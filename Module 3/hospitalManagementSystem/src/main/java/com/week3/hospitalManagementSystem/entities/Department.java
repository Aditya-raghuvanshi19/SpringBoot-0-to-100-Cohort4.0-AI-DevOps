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

    //* unidirectional mapping no mapping in Doctor - this is head_Of
    @OneToOne
    @JoinColumn(nullable = false)
    private Doctor headDoctor;

    //* unidirectional mapping no mapping in Doctor - this is assigned_to
    @ManyToMany
    private Set<Doctor> doctors = new HashSet<>();

}
// here in the ManyToMany relation hibernate will create join table for doctor and department name - department_doctors and having column - department_id and doctors_id only