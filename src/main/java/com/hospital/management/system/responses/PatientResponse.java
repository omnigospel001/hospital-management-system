package com.hospital.management.system.responses;

import com.hospital.management.system.models.Address;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String otherNames;
    private String nationalId;
    private String phone;
    private String email;
    private LocalDate dateOfBirth;
    private Address address;
}

