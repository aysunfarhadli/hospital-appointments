package com.ltc.HospitalManagementSystem.repository;

import com.ltc.HospitalManagementSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
