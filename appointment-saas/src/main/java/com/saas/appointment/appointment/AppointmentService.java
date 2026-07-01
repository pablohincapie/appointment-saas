package com.saas.appointment.appointment;

import com.saas.appointment.appointment.dto.CreateAppointmentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository repository;

    public Appointment create(
            CreateAppointmentRequest request) {

        Appointment appointment =
                Appointment.builder()
                        .customerName(
                                request.customerName())
                        .customerPhone(
                                request.customerPhone())
                        .appointmentDate(
                                request.appointmentDate())
                        .status(
                                AppointmentStatus.SCHEDULED)
                        .build();

        return repository.save(appointment);
    }
    public List<Appointment> findAll() {
        return repository.findAll();
    }

}