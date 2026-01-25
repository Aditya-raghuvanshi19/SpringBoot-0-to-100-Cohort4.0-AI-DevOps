package com.week3.hospitalManagementSystem.entities;


import com.week3.hospitalManagementSystem.entities.types.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@ToString
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate birthDate;

    private String email;

    private String gender;

    @Enumerated(value = EnumType.STRING)//? by default the EnumType is ORDINAL , but the value store in the Table regarding this is index, so value so to showcase exact value we change it to STRING
    private BloodGroupType bloodGroup;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne
    //? naming of this column is: this name + other table P.K name , but now changed
    @JoinColumn(name = "Patient_insurance" , unique = true) // this should be always on owing side ,
    private Insurance insurance; //owning side

    //! for the byDirectional mapping we are doing this so that from the patient we can access that , but a new column will not create in this

    @OneToMany(mappedBy = "patient") // inverse side
    private List<Appointment> appointments = new ArrayList<>();
}
