package com.ltc.HospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;

    @Column(length = 1000)
    private String notes;

    // FetchType.EAGER → randevu siyahisi gelende hekim adi hemise lazimdir (qayda 6),
    // ona gore N+1 ehtimalindansa birbasa JOIN ile getirmek performans ucun daha yaxsidir.
    // CascadeType YOXDUR → randevu silinende hekim silinmemelidir (tek istiqametli cascade).
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    // FetchType.LAZY → xeste melumati hemise lazim deyil, teleb olunanda yuklensin.
    // CascadeType YOXDUR → randevu silinende xeste silinmemelidir.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
}
