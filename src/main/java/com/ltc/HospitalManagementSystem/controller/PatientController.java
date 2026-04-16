package com.ltc.HospitalManagementSystem.controller;

import com.ltc.HospitalManagementSystem.entity.Patient;
import com.ltc.HospitalManagementSystem.repository.PatientRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Patients", description = "Xeste emeliyyatlari")
public class PatientController {

    private final PatientRepository patientRepository;

    public record PatientDto(Long id, String name, LocalDate birthDate) {
        public static PatientDto from(Patient p) {
            return new PatientDto(p.getId(), p.getName(), p.getBirthDate());
        }
    }

    public record CreatePatientRequest(String name, LocalDate birthDate) {}

    @GetMapping
    @Operation(summary = "Butun xesteler")
    public List<PatientDto> list() {
        return patientRepository.findAll().stream().map(PatientDto::from).toList();
    }

    @PostMapping
    @Operation(summary = "Yeni xeste yarat")
    public PatientDto create(@RequestBody CreatePatientRequest req) {
        Patient p = patientRepository.save(
                Patient.builder().name(req.name()).birthDate(req.birthDate()).build()
        );
        return PatientDto.from(p);
    }
}
