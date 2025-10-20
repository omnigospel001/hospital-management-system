package com.hospital.management.system.services;

import com.hospital.management.system.requests.DoctorRequest;
import com.hospital.management.system.responses.DoctorResponse;

import java.util.List;

public interface DoctorService {
    DoctorResponse create(DoctorRequest req);
    DoctorResponse getById(Long id);
    List<DoctorResponse> getAll();
}

