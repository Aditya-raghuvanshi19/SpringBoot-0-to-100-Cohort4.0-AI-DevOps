package com.week3.hospitalManagementSystem.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString // not good in prod
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    //? many appointment to one patient
    @ManyToOne(fetch = FetchType.LAZY)//with this lazy type it will not fetch patient , by default it is eager
    @JoinColumn(nullable = false) //? if want to modify the joinColumn property
    @ToString.Exclude
    @JsonIgnore
    private Patient patient; //owning side

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    @ToString.Exclude
    @JsonIgnore
    private Doctor doctor;
}
// the above due to @ManyToOne annotation the Patient and Doctor will become Fetch type is EAGER type
//? which means is that whenever we try to print the Appointment it will automatically print the Patient and Doctor by performing Join query

// so to safe from this we can do @ManyToOne(fetch = FetchType.LAZY) so it will not print unless we explicitly call getPatient
// or @ToString.Exclude - in the ToString this is only working
// or in the real world way do - @JsonIgnore
// or create a different DTO and return that DTO