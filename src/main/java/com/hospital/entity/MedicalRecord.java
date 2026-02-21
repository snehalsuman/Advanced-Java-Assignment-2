package com.hospital.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate recordDate;
    private String diagnosis;
    private String notes;

    public void setRecordDate(LocalDate now) {
    }

    public void setDiagnosis(String flu) {
    }

    public void setNotes(String s) {
    }

    // getters and setters
}