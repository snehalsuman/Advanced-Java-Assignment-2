package com.hospital.test;

import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;

public class Task1Test {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEmf().createEntityManager();
        em.getTransaction().begin();

        MedicalRecord record = new MedicalRecord();
        record.setRecordDate(LocalDate.now());
        record.setDiagnosis("Flu");
        record.setNotes("Rest 3 days");

        Patient patient = new Patient();
        patient.setName("Snehal");
        patient.setDob(LocalDate.of(2002, 5, 10));
        patient.setBloodGroup("O+");
        patient.setPhone("9999999999");

        patient.setMedicalRecord(record);

        em.persist(patient);

        em.getTransaction().commit();
        em.close();

        System.out.println("Saved successfully!");
    }
}