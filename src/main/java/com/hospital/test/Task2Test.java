package com.hospital.test;

import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;

public class Task2Test {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEmf().createEntityManager();
        em.getTransaction().begin();

        Department cardio = new Department();
        cardio.setName("Cardiology");
        cardio.setLocation("Block A");
        cardio.setHeadDoctorName("Dr. Rao");

        Department neuro = new Department();
        neuro.setName("Neurology");
        neuro.setLocation("Block B");
        neuro.setHeadDoctorName("Dr. Shah");

        Doctor d1 = new Doctor();
        d1.setName("Dr. Smith");
        d1.setSpecialization("Heart Specialist");
        d1.setLicenseNo("LIC101");

        Doctor d2 = new Doctor();
        d2.setName("Dr. Allen");
        d2.setSpecialization("Cardio Surgeon");
        d2.setLicenseNo("LIC102");

        Doctor d3 = new Doctor();
        d3.setName("Dr. Patel");
        d3.setSpecialization("Brain Specialist");
        d3.setLicenseNo("LIC201");

        Doctor d4 = new Doctor();
        d4.setName("Dr. Mehta");
        d4.setSpecialization("Neuro Surgeon");
        d4.setLicenseNo("LIC202");

        // Use helper method 🔥
        cardio.addDoctor(d1);
        cardio.addDoctor(d2);

        neuro.addDoctor(d3);
        neuro.addDoctor(d4);

        em.persist(cardio);
        em.persist(neuro);

        em.getTransaction().commit();
        em.close();

        System.out.println("Departments & Doctors Saved!");
    }
}