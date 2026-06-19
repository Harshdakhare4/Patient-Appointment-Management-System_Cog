package com.example.patientapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "admin")
@Data
public class Admin {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "six_digit_gen")
	@SequenceGenerator(
	    name = "six_digit_gen",
	    sequenceName = "six_digit_seq",
	    initialValue = 100000,
	    allocationSize = 1
	)
    private Long adminId;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    // Free-text job title within admin staff, e.g. "SUPER_ADMIN", "MANAGER"
    // Different from the Role enum (PATIENT/DOCTOR/ADMIN) which is a system concept
    private String role;

    @JsonIgnore
    private String password;
}