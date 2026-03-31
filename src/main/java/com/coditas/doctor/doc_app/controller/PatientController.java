package com.coditas.doctor.doc_app.controller;

import com.coditas.doctor.doc_app.dto.request.MedicalHistoryRequest;
import com.coditas.doctor.doc_app.dto.request.PatientRequest;
import com.coditas.doctor.doc_app.dto.response.MedicalHistoryResponse;
import com.coditas.doctor.doc_app.dto.response.PatientResponse;
import com.coditas.doctor.doc_app.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // API 1: Register a New Patient
    @PostMapping
    public ResponseEntity<PatientResponse> registerPatient(@Valid @RequestBody PatientRequest request) {
        PatientResponse saved = patientService.registerPatient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // API 2: View All Patients
    @GetMapping
    public ResponseEntity<List<PatientResponse>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    // API 3: View Patient Details by ID
    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    // API 4: View Medical History of a Patient
    @GetMapping("/{id}/medical-history")
    public ResponseEntity<MedicalHistoryResponse> getMedicalHistory(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getMedicalHistoryByPatientId(id));
    }

    // API 5: Update Patient Details
    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable Long id, @Valid @RequestBody PatientRequest request) {
        return ResponseEntity.ok(patientService.updatePatient(id, request));
    }

    // API 7: Delete a Patient (cascades to medical history)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // API 9: Add Medical History to an Existing Patient
    @PostMapping("/{id}/medical-history")
    public ResponseEntity<PatientResponse> addMedicalHistory(@PathVariable Long id,
            @Valid @RequestBody MedicalHistoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.addMedicalHistory(id, request));
    }

    // API 10: Find Patients by Blood Group
    @GetMapping("/blood-group/{bloodGroup}")
    public ResponseEntity<List<PatientResponse>> getPatientsByBloodGroup(@PathVariable String bloodGroup) {
        List<PatientResponse> patients = patientService.getPatientsByBloodGroup(bloodGroup);
        return ResponseEntity.ok(patients);
    }
}
