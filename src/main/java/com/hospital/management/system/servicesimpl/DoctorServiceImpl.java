package com.hospital.management.system.servicesimpl;

import com.hospital.management.system.mappers.DoctorMapper;
import com.hospital.management.system.models.Doctor;
import com.hospital.management.system.repostories.DoctorRepository;
import com.hospital.management.system.requests.DoctorRequest;
import com.hospital.management.system.responses.DoctorResponse;
import com.hospital.management.system.services.DoctorService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public DoctorResponse create(DoctorRequest req) {
        Doctor doc = DoctorMapper.toEntity(req);
        Doctor saved = doctorRepository.save(doc);
        return DoctorMapper.toResponse(saved);
    }

    @Override
    @Cacheable(value = "doctors", key = "#id")
    public DoctorResponse getById(Long id) {
        return doctorRepository.findById(id).map(DoctorMapper::toResponse).orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    @Override
    @Cacheable(value = "doctors", key = "'all'")
    public List<DoctorResponse> getAll() {
        return doctorRepository.findAll().stream().map(DoctorMapper::toResponse).collect(Collectors.toList());
    }
}

