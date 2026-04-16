package com.ltc.HospitalManagementSystem.controller;

import com.ltc.HospitalManagementSystem.entity.Doctor;
import com.ltc.HospitalManagementSystem.repository.DoctorRepository;
import com.ltc.HospitalManagementSystem.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Doctors", description = "Hekim emeliyyatlari")
public class DoctorController {

    private final DoctorRepository doctorRepository;
    private final AppointmentService appointmentService;

    public record DoctorDto(Long id, String name, String specialty) {
        public static DoctorDto from(Doctor d) {
            return new DoctorDto(d.getId(), d.getName(), d.getSpecialty());
        }
    }

    public record CreateDoctorRequest(String name, String specialty) {}

    @GetMapping
    @Operation(summary = "Butun hekimler")
    public List<DoctorDto> list() {
        return doctorRepository.findAll().stream().map(DoctorDto::from).toList();
    }

    @PostMapping
    @Operation(summary = "Yeni hekim yarat")
    public DoctorDto create(@RequestBody CreateDoctorRequest req) {
        Doctor d = doctorRepository.save(
                Doctor.builder().name(req.name()).specialty(req.specialty()).build()
        );
        return DoctorDto.from(d);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Hekimi ve onun butun randevularini sil")
    public void delete(@PathVariable Long id) {
        appointmentService.deleteDoctor(id);
    }
}
