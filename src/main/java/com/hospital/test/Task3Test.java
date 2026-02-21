package com.hospital.test;

import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDateTime;

public class Task3Test {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEmf().createEntityManager();
        em.getTransaction().begin();

        Doctor doctor = new Doctor();
        doctor.setName("Dr. Strange");
        doctor.setSpecialization("General Physician");
        doctor.setLicenseNo("LIC500");

        Appointment a1 = new Appointment();
        a1.setAppointDate(LocalDateTime.now().plusDays(1));
        a1.setStatus("SCHEDULED");
        a1.setReason("Fever");

        Appointment a2 = new Appointment();
        a2.setAppointDate(LocalDateTime.now().plusDays(2));
        a2.setStatus("SCHEDULED");
        a2.setReason("Cold");

        Appointment a3 = new Appointment();
        a3.setAppointDate(LocalDateTime.now().plusDays(3));
        a3.setStatus("CANCELLED");
        a3.setReason("Checkup");

        doctor.getAppointments().add(a1);
        doctor.getAppointments().add(a2);
        doctor.getAppointments().add(a3);

        em.persist(doctor);

        em.getTransaction().commit();
        em.close();

        System.out.println("Doctor with Appointments Saved!");
    }
}