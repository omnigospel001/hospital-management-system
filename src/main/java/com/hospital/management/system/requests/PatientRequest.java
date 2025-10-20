package com.hospital.management.system.requests;

import com.hospital.management.system.models.Address;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientRequest {
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    private String otherNames;
    private String nationalId;
    private String phone;
    private String email;
    private LocalDate dateOfBirth;
    private Address address;
}

