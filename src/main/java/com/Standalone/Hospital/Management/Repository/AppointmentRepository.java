package com.Standalone.Hospital.Management.Repository;

import com.Standalone.Hospital.Management.Model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
}
