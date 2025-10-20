package com.hospital.management.system.servicesimpl;

import com.hospital.management.system.mappers.PatientMapper;
import com.hospital.management.system.models.Patient;
import com.hospital.management.system.repostories.PatientRepository;
import com.hospital.management.system.requests.PatientRequest;
import com.hospital.management.system.responses.PatientResponse;
import com.hospital.management.system.services.PatientService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    @Transactional
    public PatientResponse create(PatientRequest request) {
        Patient patient = PatientMapper.toEntity(request);
        Patient saved = patientRepository.save(patient);
        return PatientMapper.toResponse(saved);
    }

    @Override
    @Transactional
    @CachePut(value = "patients", key = "#id")
    public PatientResponse update(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setOtherNames(request.getOtherNames());
        patient.setNationalId(request.getNationalId());
        patient.setPhone(request.getPhone());
        patient.setEmail(request.getEmail());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setAddress(request.getAddress());
        Patient saved = patientRepository.save(patient);
        return PatientMapper.toResponse(saved);
    }

    @Override
    @Cacheable(value = "patients", key = "#id")
    public PatientResponse getById(Long id) {
        return patientRepository.findById(id).map(PatientMapper::toResponse).orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Override
    @Cacheable(value = "patients", key = "'all'")
    public List<PatientResponse> getAll() {
        return patientRepository.findAll().stream().map(PatientMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    @CacheEvict(value = "patients", allEntries = true)
    public void delete(Long id) {
        patientRepository.deleteById(id);
    }
}

