package com.hospital.management.system.mappers;

import com.hospital.management.system.models.Patient;
import com.hospital.management.system.requests.PatientRequest;
import com.hospital.management.system.responses.PatientResponse;

import java.io.Serializable;

public class PatientMapper {

    public static Patient toEntity(PatientRequest req) {
        if (req == null) return null;
        return Patient.builder()
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .otherNames(req.getOtherNames())
                .nationalId(req.getNationalId())
                .phone(req.getPhone())
                .email(req.getEmail())
                .dateOfBirth(req.getDateOfBirth())
                .address(req.getAddress())
                .build();
    }

    public static PatientResponse toResponse(Patient entity) {
        if (entity == null) return null;
        return PatientResponse.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .otherNames(entity.getOtherNames())
                .nationalId(entity.getNationalId())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .dateOfBirth(entity.getDateOfBirth())
                .address(entity.getAddress())
                .build();
    }

}
