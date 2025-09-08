package com.Standalone.Hospital.Management.Repository;

import com.Standalone.Hospital.Management.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}

