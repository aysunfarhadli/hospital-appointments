package com.ltc.HospitalManagementSystem.controller;

import com.ltc.HospitalManagementSystem.dto.AppointmentDto;
import com.ltc.HospitalManagementSystem.dto.CreateAppointmentRequest;
import com.ltc.HospitalManagementSystem.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@CrossOrigin
@Tag(name = "Appointments", description = "Randevu emeliyyatlari")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    @Operation(summary = "Butun randevulari gosterir")
    public List<AppointmentDto> list() {
        return appointmentService.findAll().stream().map(AppointmentDto::from).toList();
    }

    @PostMapping
    @Operation(summary = "Yeni randevu yaradir")
    public AppointmentDto create(@Valid @RequestBody CreateAppointmentRequest request) {
        return AppointmentDto.from(
                appointmentService.createAppointment(
                        request.doctorId(), request.patientId(), request.dateTime()
                )
        );
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Randevunu CANCELLED edir")
    public AppointmentDto cancel(@PathVariable Long id) {
        return AppointmentDto.from(appointmentService.cancelAppointment(id));
    }
}
