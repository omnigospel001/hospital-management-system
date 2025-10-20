package com.hospital.management.system.mappers;

import com.hospital.management.system.models.Appointment;
import com.hospital.management.system.models.Doctor;
import com.hospital.management.system.models.Patient;
import com.hospital.management.system.requests.AppointmentRequest;
import com.hospital.management.system.responses.AppointmentResponse;

public class AppointmentMapper {

    public static AppointmentResponse toResponse(Appointment appt) {
        if (appt == null) return null;
        return AppointmentResponse.builder()
                .id(appt.getId())
                .patientId(appt.getPatient().getId())
                .doctorId(appt.getDoctor().getId())
                .appointmentDateTime(appt.getAppointmentDateTime())
                .reason(appt.getReason())
                .completed(appt.isCompleted())
                .build();
    }

    public static Appointment toEntity(AppointmentRequest req, Patient patient, Doctor doctor) {
        if (req == null) return null;
        return Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentDateTime(req.getAppointmentDateTime())
                .reason(req.getReason())
                .completed(false)
                .build();
    }

}
