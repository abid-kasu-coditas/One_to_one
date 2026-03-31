package com.coditas.doctor.doc_app.service;

import com.coditas.doctor.doc_app.dto.request.MedicalHistoryRequest;
import com.coditas.doctor.doc_app.dto.request.PatientRequest;
import com.coditas.doctor.doc_app.dto.response.MedicalHistoryResponse;
import com.coditas.doctor.doc_app.dto.response.PatientResponse;

import java.util.List;

public interface PatientService {

    PatientResponse registerPatient(PatientRequest request);

    List<PatientResponse> getAllPatients();

    PatientResponse getPatientById(Long id);

    MedicalHistoryResponse getMedicalHistoryByPatientId(Long patientId);

    PatientResponse updatePatient(Long id, PatientRequest request);

    void deletePatient(Long id);

    PatientResponse addMedicalHistory(Long patientId, MedicalHistoryRequest request);

    List<PatientResponse> getPatientsByBloodGroup(String bloodGroup);
}
