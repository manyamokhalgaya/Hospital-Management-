package com.example.demo.hospitalManagement.entity;

import com.example.demo.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(
        name = "patient",
        uniqueConstraints ={
//                @UniqueConstraint(name="unique_patient_email",columnNames={"email"}),
                @UniqueConstraint(name="unique_patient_name_birthdate",columnNames = {"name","birthDate"})

        },
        indexes = {
                @Index(name="idx_patient_birthdate",columnList = "birthDate")
        }
)
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;

    private LocalDate birthDate;

    @Column(unique = true)
    private String email;

    private String gender;

    @OneToOne
    @MapsId
    private User user;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;


    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

    @OneToOne(cascade = {CascadeType.ALL},orphanRemoval = true)
    @JoinColumn(name="patient_insurance_id")
    private Insurance insurance;

    @OneToMany(mappedBy = "patient",cascade = {CascadeType.REMOVE},orphanRemoval = true,fetch = FetchType.EAGER)
    @ToString.Exclude
    private List<Appointment> appointments=new ArrayList<>();


}