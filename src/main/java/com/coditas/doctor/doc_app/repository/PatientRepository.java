package com.coditas.doctor.doc_app.repository;

import com.coditas.doctor.doc_app.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByMedicalHistory_BloodGroupIgnoreCase(String bloodGroup);
}
