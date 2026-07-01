package com.saas.appointment.appointment.dto;

import com.saas.appointment.appointment.Appointment;
import com.saas.appointment.appointment.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping
    public Appointment create(
            @RequestBody
            @Valid
            CreateAppointmentRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.findAll();
    }
}