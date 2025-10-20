package com.hospital.management.system.mappers;

import com.hospital.management.system.models.Doctor;
import com.hospital.management.system.requests.DoctorRequest;
import com.hospital.management.system.responses.DoctorResponse;

public class DoctorMapper {

    public static Doctor toEntity(DoctorRequest req) {
        if (req == null) return null;
        return Doctor.builder()
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .specialization(req.getSpecialization())
                .phone(req.getPhone())
                .email(req.getEmail())
                .build();
    }

    public static DoctorResponse toResponse(Doctor entity) {
        if (entity == null) return null;
        return DoctorResponse.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .specialization(entity.getSpecialization())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .build();
    }

}
