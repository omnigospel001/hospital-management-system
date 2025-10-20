package com.hospital.management.system.services;

import com.hospital.management.system.requests.AppointmentRequest;
import com.hospital.management.system.responses.AppointmentResponse;

import java.util.List;

public interface AppointmentService {
    AppointmentResponse create(AppointmentRequest req);
    AppointmentResponse getById(Long id);
    List<AppointmentResponse> getByDoctor(Long doctorId);
    void markCompleted(Long id);
}

