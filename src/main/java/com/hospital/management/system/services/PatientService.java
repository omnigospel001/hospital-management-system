package com.hospital.management.system.services;

import com.hospital.management.system.requests.PatientRequest;
import com.hospital.management.system.responses.PatientResponse;

import java.util.List;

public interface PatientService {
    PatientResponse create(PatientRequest request);
    PatientResponse update(Long id, PatientRequest request);
    PatientResponse getById(Long id);
    List<PatientResponse> getAll();
    void delete(Long id);
}

