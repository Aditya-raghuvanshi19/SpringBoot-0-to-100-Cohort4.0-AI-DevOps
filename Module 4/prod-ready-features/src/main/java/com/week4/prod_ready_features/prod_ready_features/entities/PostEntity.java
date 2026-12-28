package com.week4.prod_ready_features.prod_ready_features.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
//these getters and setters model mapper use to map the entity into DTO and vice versa, so if getting null then either add Data or getter and setter
//@EntityListeners(AuditingEntityListener.class) // this is the way we are creating PostEntity as a base class for Auditing , we can create a separate super class to make that Base class
@Audited
public class PostEntity extends AuditableEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    //? below annotation are came by adding Auditing Entity Listener class and below data will auto fill
//    @CreatedDate
//    @Column(nullable = false,updatable = false)
//    private LocalDateTime createdDate;
//
//    @LastModifiedDate
//    private LocalDateTime updatedDate;
//
//    @CreatedBy
//    private String createdBy;
//
//    @LastModifiedBy
//    private String updatedBy;

    // we can use the hooks for creating our own auditing , that all are actually utilise for Auditing, and these hooks are called life-cycle hooks for database

    @PrePersist
    void beforeSave(){
        System.out.println("due to this hook it called just before the first save happens(CreatedBy , CreatedDate");
    }

    @PreUpdate
    void beforeUpdate(){
        System.out.println("they all are called just before the any update happens (LastModifiedDate ,LastModifiedBy )");
    }

    @PreRemove
    void beforeDelete(){

    }


}
