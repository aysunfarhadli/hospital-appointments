package com.ltc.HospitalManagementSystem.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CreateAppointmentRequest(
        @NotNull Long doctorId,
        @NotNull Long patientId,
        @NotNull LocalDateTime dateTime
) {
}
