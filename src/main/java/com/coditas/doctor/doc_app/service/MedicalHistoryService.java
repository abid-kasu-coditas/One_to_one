package com.coditas.doctor.doc_app.service;

import com.coditas.doctor.doc_app.dto.request.MedicalHistoryRequest;
import com.coditas.doctor.doc_app.dto.response.MedicalHistoryResponse;

import java.util.List;

public interface MedicalHistoryService {

    MedicalHistoryResponse updateMedicalHistory(Long patientId, MedicalHistoryRequest request);

    List<MedicalHistoryResponse> getAllMedicalHistories();
}
