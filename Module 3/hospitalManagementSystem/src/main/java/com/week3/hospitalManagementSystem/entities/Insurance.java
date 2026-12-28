package com.week3.hospitalManagementSystem.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString //generally we not put toString with Entity
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , unique = true,length = 50)
    private String policyNumber;

    @Column(nullable = false,length = 100)
    private String provider;

    @Column(nullable = false)
    private LocalDate validUntil;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    //! for the byDirectional mapping we are doing this so that from the patient we can access that , but a new column will not create in this

    @OneToOne(mappedBy = "insurance")  //this mapped by equal to -  name should always be the same name that we have given into the patient class for targeting Insurance class - private Insurance insurance;
    @ToString.Exclude
    private Patient patient; // we want this as an inverse side so for that we reverse the mapping that this particular insurance is mapped with this patient not that this insurance mapped the patient
}

//* Owning side and the inverse side
//? patient is the owning side and insurance is the inverse side that is why only patient have insurance id but insurance not have patient id
// so with this their is no any new column will formed in insurance table

