package com.ltc.HospitalManagementSystem.service;

import com.ltc.HospitalManagementSystem.entity.Appointment;
import com.ltc.HospitalManagementSystem.entity.AppointmentStatus;
import com.ltc.HospitalManagementSystem.entity.Doctor;
import com.ltc.HospitalManagementSystem.entity.Patient;
import com.ltc.HospitalManagementSystem.repository.AppointmentRepository;
import com.ltc.HospitalManagementSystem.repository.DoctorRepository;
import com.ltc.HospitalManagementSystem.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Long doctorId, Long patientId, LocalDateTime dateTime) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor tapilmadi: " + doctorId));
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient tapilmadi: " + patientId));

        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .dateTime(dateTime)
                .status(AppointmentStatus.SCHEDULED)
                .build();

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment tapilmadi: " + appointmentId));
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return appointment;
    }

    @Transactional
    public void deleteDoctor(Long doctorId) {
        // Cascade ALL + orphanRemoval hekimin butun randevularini avtomatik silecek.
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Doctor tapilmadi: " + doctorId));
        doctorRepository.delete(doctor);
    }

    @Transactional(readOnly = true)
    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }
}
