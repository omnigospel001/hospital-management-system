package com.hospital.management.system.servicesimpl;

import com.hospital.management.system.mappers.AppointmentMapper;
import com.hospital.management.system.models.Appointment;
import com.hospital.management.system.models.Doctor;
import com.hospital.management.system.models.Patient;
import com.hospital.management.system.repostories.AppointmentRepository;
import com.hospital.management.system.repostories.DoctorRepository;
import com.hospital.management.system.repostories.PatientRepository;
import com.hospital.management.system.requests.AppointmentRequest;
import com.hospital.management.system.responses.AppointmentResponse;
import com.hospital.management.system.services.AppointmentService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, PatientRepository patientRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    @Transactional
    public AppointmentResponse create(AppointmentRequest req) {
        Patient patient = patientRepository.findById(req.getPatientId()).orElseThrow(() -> new RuntimeException("Patient not found"));
        Doctor doctor = doctorRepository.findById(req.getDoctorId()).orElseThrow(() -> new RuntimeException("Doctor not found"));
        Appointment appt = AppointmentMapper.toEntity(req, patient, doctor);
        Appointment saved = appointmentRepository.save(appt);
        return AppointmentMapper.toResponse(saved);
    }

    @Override
    @Cacheable(value = "appointments", key = "#id")
    public AppointmentResponse getById(Long id) {
        return appointmentRepository.findById(id).map(AppointmentMapper::toResponse).orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @Override
    @Cacheable(value = "appointments", key = "'doctor_'+#doctorId")
    public List<AppointmentResponse> getByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorIdAndCompletedFalse(doctorId).stream().map(AppointmentMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    @CachePut(value = "appointments", key = "#id")
    public void markCompleted(Long id) {
        Appointment appt = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
        appt.setCompleted(true);
        appointmentRepository.save(appt);
    }
}

