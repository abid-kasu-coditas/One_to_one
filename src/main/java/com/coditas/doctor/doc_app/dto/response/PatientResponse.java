package com.coditas.doctor.doc_app.dto.response;

public class PatientResponse {

    private Long id;
    private String name;
    private int age;
    private String gender;
    private String mobileNumber;
    private MedicalHistoryResponse medicalHistory;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public MedicalHistoryResponse getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(MedicalHistoryResponse medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
}
