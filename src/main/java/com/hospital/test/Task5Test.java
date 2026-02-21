package com.hospital.test;

import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;

public class Task5Test {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEmf().createEntityManager();
        em.getTransaction().begin();

        Doctor d1 = new Doctor();
        d1.setName("Dr. Sharma");
        d1.setSpecialization("Cardiologist");
        d1.setLicenseNo("LIC900");

        Doctor d2 = new Doctor();
        d2.setName("Dr. Verma");
        d2.setSpecialization("Neurologist");
        d2.setLicenseNo("LIC901");

        Patient p1 = new Patient();
        p1.setName("Amit");
        p1.setBloodGroup("O+");
        p1.setPhone("9999991111");

        Patient p2 = new Patient();
        p2.setName("Riya");
        p2.setBloodGroup("A+");
        p2.setPhone("8888882222");

        // 🔥 Use helper method
        d1.addPatient(p1);
        d1.addPatient(p2);

        d2.addPatient(p1);

        em.persist(d1);
        em.persist(d2);

        em.getTransaction().commit();
        em.close();

        System.out.println("Many-to-Many Saved!");
    }
}