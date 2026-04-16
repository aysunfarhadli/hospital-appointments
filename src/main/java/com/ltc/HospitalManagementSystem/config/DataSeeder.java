package com.ltc.HospitalManagementSystem.config;

import com.ltc.HospitalManagementSystem.entity.Doctor;
import com.ltc.HospitalManagementSystem.entity.Patient;
import com.ltc.HospitalManagementSystem.repository.DoctorRepository;
import com.ltc.HospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Override
    public void run(String... args) {
        if (doctorRepository.count() == 0) {
            doctorRepository.save(Doctor.builder().name("Dr. Elvin Memmedov").specialty("Kardioloq").build());
            doctorRepository.save(Doctor.builder().name("Dr. Leyla Huseynova").specialty("Nevroloq").build());
            doctorRepository.save(Doctor.builder().name("Dr. Rauf Aliyev").specialty("Pediatr").build());
        }
        if (patientRepository.count() == 0) {
            patientRepository.save(Patient.builder().name("Aysun Ferhadli").birthDate(LocalDate.of(2000, 5, 12)).build());
            patientRepository.save(Patient.builder().name("Kamran Sadiqov").birthDate(LocalDate.of(1995, 3, 3)).build());
            patientRepository.save(Patient.builder().name("Narmin Bayramova").birthDate(LocalDate.of(1988, 11, 21)).build());
        }
    }
}
