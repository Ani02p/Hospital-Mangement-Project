package com.Standalone.Hospital.Management.Controller;


import com.Standalone.Hospital.Management.Model.Appointment;
import com.Standalone.Hospital.Management.Model.Doctor;
import com.Standalone.Hospital.Management.Model.Patient;
import com.Standalone.Hospital.Management.Repository.AppointmentRepository;
import com.Standalone.Hospital.Management.Repository.DoctorRepository;
import com.Standalone.Hospital.Management.Repository.PatientRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentController(AppointmentRepository appointmentRepository,
                                 PatientRepository patientRepository,
                                 DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @PostMapping
    public Appointment createAppointment(@RequestParam Long patientId,
                                         @RequestParam Long doctorId,
                                         @RequestParam String dateTime) {
        Patient patient = patientRepository.findById(patientId).orElse(null);
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);

        if (patient == null || doctor == null) {
            return null; // simple validation
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(java.time.LocalDateTime.parse(dateTime));

        return appointmentRepository.save(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        appointmentRepository.deleteById(id);
    }
}
