package com.coditas.doctor.doc_app.controller;

import com.coditas.doctor.doc_app.dto.request.MedicalHistoryRequest;
import com.coditas.doctor.doc_app.dto.response.MedicalHistoryResponse;
import com.coditas.doctor.doc_app.service.MedicalHistoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-histories")
public class MedicalHistoryController {

    private final MedicalHistoryService medicalHistoryService;

    public MedicalHistoryController(MedicalHistoryService medicalHistoryService) {
        this.medicalHistoryService = medicalHistoryService;
    }

    // API 6: Update Medical History
    @PutMapping("/patient/{patientId}")
    public ResponseEntity<MedicalHistoryResponse> updateMedicalHistory(@PathVariable Long patientId,
            @Valid @RequestBody MedicalHistoryRequest request) {
        return ResponseEntity.ok(medicalHistoryService.updateMedicalHistory(patientId, request));
    }

    // API 8: View All Medical Histories
    @GetMapping
    public ResponseEntity<List<MedicalHistoryResponse>> getAllMedicalHistories() {
        return ResponseEntity.ok(medicalHistoryService.getAllMedicalHistories());
    }
}
