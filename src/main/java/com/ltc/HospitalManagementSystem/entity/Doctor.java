package com.ltc.HospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String specialty;

    // FetchType.LAZY → hekim cekilende yuzlerle randevu avtomatik yuklenmesin (qayda 7).
    // CascadeType.ALL + orphanRemoval = hekim silinende randevular da silinsin (qayda 4).
    @OneToMany(
            mappedBy = "doctor",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<Appointment> appointments = new ArrayList<>();
}
