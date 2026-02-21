package com.hospital.test;

import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task4Test {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEmf().createEntityManager();
        em.getTransaction().begin();

        // Appointment WITH Prescription
        Appointment a1 = new Appointment();
        a1.setAppointDate(LocalDateTime.now());
        a1.setStatus("COMPLETED");
        a1.setReason("High Fever");

        Prescription p1 = new Prescription();
        p1.setMedicines("Paracetamol");
        p1.setDosage("2 times daily");
        p1.setIssuedDate(LocalDate.now());
        p1.setActive(true);

        a1.setPrescription(p1);

        // Appointment WITHOUT Prescription
        Appointment a2 = new Appointment();
        a2.setAppointDate(LocalDateTime.now().plusDays(1));
        a2.setStatus("SCHEDULED");
        a2.setReason("Routine Checkup");

        em.persist(a1);
        em.persist(a2);

        em.getTransaction().commit();
        em.close();

        System.out.println("Appointments saved!");
    }
}