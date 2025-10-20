package com.hospital.management.system.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorRequest {
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    private String specialization;
    private String phone;
    private String email;
}

