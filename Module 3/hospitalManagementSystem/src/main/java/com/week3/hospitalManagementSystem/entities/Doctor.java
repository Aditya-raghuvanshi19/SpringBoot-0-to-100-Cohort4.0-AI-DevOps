package com.week3.hospitalManagementSystem.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String name;

    @Column(length = 100)
    private String specialization;

    @Column(nullable = false,unique = true,length = 100)
    private String email;

    //* bidirectional mapping
    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments=new ArrayList<>();
}

// its safe to create mappedBy filed in case of ManyTOOne or OneToMany mapping concept because - hibernate would create join tale for this so its imp to do this
