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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate birthDate;

    private String email;

    private String gender;

    @Enumerated(value = EnumType.STRING)//? this line is used only because - by default the EnumType is ORDINAL , and the value will store in the Table regarding this is index(0,1,2), so value to showcase exact value in the db we change it to STRING
    private BloodGroupType bloodGroup;

    @CreationTimestamp
    private LocalDateTime createdAt;

    // association annotation
   // @OneToOne(cascade={CascadeType.PERSIST,CascadeType.MERGE}) //with the cascade if parent will change, the child will also  change accordingly , if parent go from transient state to persistent state child will also go, It is necessary that both should be in same state. that is how the new insurance got store into the already persistent state patient
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY) // we put orhan removal on the parent side because parent told how the child should work
    //? naming of this column is: this name + other table P.K name , but now changed
    @JoinColumn(name = "Patient_insurance" , unique = true) // this join Column should be always on owing side ,
    private Insurance insurance; //owning side


    //! for the byDirectional mapping we are doing this so that from the patient we can access that , but a new column will not create in this

    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL, fetch = FetchType.EAGER) // inverse side
    // in this Eager type of fetch the hibernate will write a very inefficient query to get all the appointments of each patient and that is called N+1 query problem , where 1 query is to fetch N patient and then N query to get appointment of each of those N patient so total N+1 query , so better to write own method
   // @ToString.Exclude
    private Set<Appointment> appointments = new HashSet<>();
}

//? Cascade types
// PERSIST - when you persist parent in the db for the first time then if you have child which is not persisted then that will also gonna persist in the db
// MERGE - if you update the parent in the  db the child will also update in the db
// REMOVE - if parent remove the child will also remove
// REFRESH
//DETACH
// ALL - it will handle all


//? if we delete the patient will appointment will also delete ..?
// so here the patient is the inverse side means that relationship is driving by appointment (patient side would not take care of the relationship here )
//? well this define in the JPA domain
// while in the data domain we have different which is called as parent side and child side
// as we do not want to delete the patient if appointment is delete but if patient is deleted we do not need appointment so , patient should become the parent and appointment as child
// so for this we define the Cascade Type here only in the patient side
//  @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL)

//? the entity which have the foreign key will own the relationship and the other side will know as inverse side


// by default the fetch type is eager means when you try to fetch patient it will do a left join and also fetch insurance of the patient to show the insurance , so its better to optimise the query time and for that put fetch type lazy and when we necessarily want the insurance then we can call gerInsurance method
// All to-one associations are eagerly loaded by default , Note: In contrast, to-many relationships (@OneToMany and @ManyToMany) default to FetchType.LAZY