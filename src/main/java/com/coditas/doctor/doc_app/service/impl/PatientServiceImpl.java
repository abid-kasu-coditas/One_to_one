package com.coditas.doctor.doc_app.service.impl;

import com.coditas.doctor.doc_app.dto.request.MedicalHistoryRequest;
import com.coditas.doctor.doc_app.dto.request.PatientRequest;
import com.coditas.doctor.doc_app.dto.response.MedicalHistoryResponse;
import com.coditas.doctor.doc_app.dto.response.PatientResponse;
import com.coditas.doctor.doc_app.entity.MedicalHistory;
import com.coditas.doctor.doc_app.entity.Patient;
import com.coditas.doctor.doc_app.exception.BadRequestException;
import com.coditas.doctor.doc_app.exception.ResourceNotFoundException;
import com.coditas.doctor.doc_app.repository.PatientRepository;
import com.coditas.doctor.doc_app.service.PatientService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public PatientResponse registerPatient(PatientRequest request) {
        Patient patient = new Patient();
        applyPatientRequest(patient, request);
        return toPatientResponse(patientRepository.save(patient));
    }

    @Override
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::toPatientResponse)
                .toList();
    }

    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return toPatientResponse(patient);
    }

    @Override
    public MedicalHistoryResponse getMedicalHistoryByPatientId(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        if (patient.getMedicalHistory() == null) {
            throw new ResourceNotFoundException("Medical history not found for patient id: " + patientId);
        }
        return toMedicalHistoryResponse(patient.getMedicalHistory());
    }

    @Override
    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        applyPatientRequest(patient, request);
        return toPatientResponse(patientRepository.save(patient));
    }

    @Override
    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        patientRepository.delete(patient);
    }

    @Override
    public PatientResponse addMedicalHistory(Long patientId, MedicalHistoryRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        if (patient.getMedicalHistory() != null) {
            throw new BadRequestException("Patient already has a medical history");
        }

        MedicalHistory medicalHistory = new MedicalHistory();
        applyMedicalHistoryRequest(medicalHistory, request);
        patient.setMedicalHistory(medicalHistory);

        return toPatientResponse(patientRepository.save(patient));
    }

    @Override
    public List<PatientResponse> getPatientsByBloodGroup(String bloodGroup) {
        return patientRepository.findByMedicalHistory_BloodGroupIgnoreCase(bloodGroup)
                .stream()
                .map(this::toPatientResponse)
                .toList();
    }

    private void applyPatientRequest(Patient patient, PatientRequest request) {
        patient.setName(request.getName());
        patient.setAge(request.getAge());
        patient.setGender(request.getGender());
        patient.setMobileNumber(request.getMobileNumber());
    }

    private void applyMedicalHistoryRequest(MedicalHistory medicalHistory, MedicalHistoryRequest request) {
        medicalHistory.setBloodGroup(request.getBloodGroup());
        medicalHistory.setAllergies(request.getAllergies());
        medicalHistory.setPastDiseases(request.getPastDiseases());
        medicalHistory.setCurrentMedication(request.getCurrentMedication());
    }

    private PatientResponse toPatientResponse(Patient patient) {
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setName(patient.getName());
        response.setAge(patient.getAge());
        response.setGender(patient.getGender());
        response.setMobileNumber(patient.getMobileNumber());
        response.setMedicalHistory(toMedicalHistoryResponse(patient.getMedicalHistory()));
        return response;
    }

    private MedicalHistoryResponse toMedicalHistoryResponse(MedicalHistory medicalHistory) {
        if (medicalHistory == null) {
            return null;
        }
        MedicalHistoryResponse response = new MedicalHistoryResponse();
        response.setId(medicalHistory.getId());
        response.setBloodGroup(medicalHistory.getBloodGroup());
        response.setAllergies(medicalHistory.getAllergies());
        response.setPastDiseases(medicalHistory.getPastDiseases());
        response.setCurrentMedication(medicalHistory.getCurrentMedication());
        return response;
    }
}
