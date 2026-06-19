package com.example.patientapp.service;

//import static org.junit.jupiter.api.Assertions.*;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.example.patientapp.model.*;
//import com.example.patientapp.repository.*;
//
//@SpringBootTest
//@Transactional
public class AdminServiceTest {
	
//	@Autowired private PrescriptionService prescriptionService;
//    @Autowired private PrescriptionRepository prescriptionRepository;
//    @Autowired private PatientRepository patientRepository;
//    @Autowired private DoctorRepository doctorRepository;
//    @Autowired private AppointmentRepository appointmentRepository;
//
//    private Doctor savedDoctor;
//    private Patient savedPatient;
//    private Appointment savedAppointment;
//
//    @BeforeEach
//    void setUp() {
//        // Setup raw entities in the actual H2 database
//        Doctor doctor = new Doctor();
//        savedDoctor = doctorRepository.save(doctor);
//
//        Patient patient = new Patient();
//        patient.setDob(LocalDate.of(2000, 1, 1));
//        savedPatient = patientRepository.save(patient);
//
//        Appointment appointment = new Appointment();
//        appointment.setDoctor(savedDoctor);
//        appointment.setPatient(savedPatient);
//        appointment.setStatus(AppointmentStatus.PENDING);
//        savedAppointment = appointmentRepository.save(appointment);
//    }
//
//    // 1. Test addPrescription
//    @Test
//    void testAddPrescription() {
//        Prescription prescription = new Prescription();
//        prescription.setItems(new ArrayList<>());
//
//        Prescription saved = prescriptionService.addPrescription(
//            prescription, savedDoctor.getDoctorId(), savedAppointment.getAppointmentId()
//        );
//
//        assertNotNull(saved.getPrescriptionId());
//        assertEquals(AppointmentStatus.COMPLETED, savedAppointment.getStatus());
//    }
//
//    // 2. Test getAllPrescriptions
//    @Test
//    void testGetAllPrescriptions() {
//        Prescription prescription = new Prescription();
//        prescription.setPatient(savedPatient);
//        prescriptionRepository.save(prescription);
//
//        List<Prescription> list = prescriptionService.getAllPrescriptions(savedPatient.getPatientId());
//        
//        assertFalse(list.isEmpty());
//    }
//
//    // 3. Test getPrescription
//    @Test
//    void testGetPrescription() {
//        Prescription prescription = new Prescription();
//        Prescription saved = prescriptionRepository.save(prescription);
//
//        Prescription found = prescriptionService.getPrescription(saved.getPrescriptionId());
//        
//        assertNotNull(found);
//    }
//
//    // 4. Test deletePrescription
//    @Test
//    void testDeletePrescription() {
//        Prescription prescription = new Prescription();
//        prescription.setDoctor(savedDoctor);
//        Prescription saved = prescriptionRepository.save(prescription);
//
//        prescriptionService.deletePrescription(saved.getPrescriptionId(), savedDoctor.getDoctorId());
//
//        assertFalse(prescriptionRepository.findById(saved.getPrescriptionId()).isPresent());
//    }
//
//    // 5. Test updatePrescription
//    @Test
//    void testUpdatePrescription() {
//        Prescription prescription = new Prescription();
//        prescription.setDoctor(savedDoctor);
//        prescription.setRemarks("Old Remarks");
//        Prescription saved = prescriptionRepository.save(prescription);
//
//        Prescription updatedData = new Prescription();
//        updatedData.setRemarks("New Remarks");
//
//        Prescription result = prescriptionService.updatePrescription(
//            saved.getPrescriptionId(), savedDoctor.getDoctorId(), updatedData
//        );
//
//        assertEquals("New Remarks", result.getRemarks());
//    }


}
