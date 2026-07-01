package com.saas.appointment.appointment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CreateAppointmentRequest(

        @NotBlank
        String customerName,

        @NotBlank
        String customerPhone,

        @NotNull
        LocalDateTime appointmentDate

) {
}
