package com.ltc.HospitalManagementSystem.dto;

import com.ltc.HospitalManagementSystem.entity.Appointment;
import com.ltc.HospitalManagementSystem.entity.AppointmentStatus;

import java.time.LocalDateTime;

public record AppointmentDto(
        Long id,
        LocalDateTime dateTime,
        AppointmentStatus status,
        String notes,
        Long doctorId,
        String doctorName,
        String doctorSpecialty,
        Long patientId,
        String patientName
) {
    public static AppointmentDto from(Appointment a) {
        return new AppointmentDto(
                a.getId(),
                a.getDateTime(),
                a.getStatus(),
                a.getNotes(),
                a.getDoctor().getId(),
                a.getDoctor().getName(),
                a.getDoctor().getSpecialty(),
                a.getPatient().getId(),
                a.getPatient().getName()
        );
    }
}
