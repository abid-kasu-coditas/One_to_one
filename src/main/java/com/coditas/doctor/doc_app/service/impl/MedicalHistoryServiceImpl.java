package com.coditas.doctor.doc_app.service.impl;

import com.coditas.doctor.doc_app.dto.request.MedicalHistoryRequest;
import com.coditas.doctor.doc_app.dto.response.MedicalHistoryResponse;
import com.coditas.doctor.doc_app.entity.MedicalHistory;
import com.coditas.doctor.doc_app.entity.Patient;
import com.coditas.doctor.doc_app.exception.ResourceNotFoundException;
import com.coditas.doctor.doc_app.repository.MedicalHistoryRepository;
import com.coditas.doctor.doc_app.repository.PatientRepository;
import com.coditas.doctor.doc_app.service.MedicalHistoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalHistoryServiceImpl implements MedicalHistoryService {

    private final MedicalHistoryRepository medicalHistoryRepository;
    private final PatientRepository patientRepository;

    public MedicalHistoryServiceImpl(MedicalHistoryRepository medicalHistoryRepository,
                                     PatientRepository patientRepository) {
        this.medicalHistoryRepository = medicalHistoryRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public MedicalHistoryResponse updateMedicalHistory(Long patientId, MedicalHistoryRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        MedicalHistory existing = patient.getMedicalHistory();
        if (existing == null) {
            throw new ResourceNotFoundException("Medical history not found for patient id: " + patientId);
        }

        existing.setBloodGroup(request.getBloodGroup());
        existing.setAllergies(request.getAllergies());
        existing.setPastDiseases(request.getPastDiseases());
        existing.setCurrentMedication(request.getCurrentMedication());

        return toResponse(medicalHistoryRepository.save(existing));
    }

    @Override
    public List<MedicalHistoryResponse> getAllMedicalHistories() {
        return medicalHistoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private MedicalHistoryResponse toResponse(MedicalHistory medicalHistory) {
        MedicalHistoryResponse response = new MedicalHistoryResponse();
        response.setId(medicalHistory.getId());
        response.setBloodGroup(medicalHistory.getBloodGroup());
        response.setAllergies(medicalHistory.getAllergies());
        response.setPastDiseases(medicalHistory.getPastDiseases());
        response.setCurrentMedication(medicalHistory.getCurrentMedication());
        return response;
    }
}
