package com.bidirectionalmapping.onetomany;


import com.onetomany.Emp;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class Driver {
    public static void main(String[] args){
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("teacher-persistence-unit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();

        t.begin();

//        Department d = new Department();
//        d.setId(1);
//        d.setName("Account");
//
//        Employe e1 = new Employe();
//        e1.setId(100);
//        e1.setName("Rohan");
//        e1.setD(d);
//
//        Employe e2 = new Employe();
//        e2.setId(101);
//        e2.setName("Ritik");
//        e2.setD(d);
//
//        Employe e3 = new Employe();
//        e3.setId(103);
//        e3.setName("vixi");
//        e3.setD(d);
//
//        List<Employe> emp = new ArrayList<>();
//        emp.add(e1);
//        emp.add(e2);
//        emp.add(e3);
//
//        d.setEmp(emp);
//
//        em.persist(d);
//        em.persist(e1);
//        em.persist(e2);
//        em.persist(e3);

//        //adding new dept assigning existing emp
//        Employe e = em.find(Employe.class, 100);
//        Department d = new Department();
//        d.setId(2);
//        d.setName("It");
//        if (e != null) {
//            List<Employe> emp = new ArrayList<>();
//            emp.add(e);
//            d.setEmp(emp);
//
//            e.setD(d);       // Essential: updates the owning side
//            em.persist(d);
//
//            // No em.persist(e): em.find() already returned a managed entity
//        } else {
//            throw new IllegalArgumentException("Employee 100 was not found");
//        }


        //create a new emp assign existing dept
//        Department d = em.find(Department.class, 2);
//
//        if (d == null) {
//            throw new IllegalArgumentException("Department 2 was not found");
//        }
//
//        Employe e = new Employe();
//        e.setId(104);
//        e.setName("Alpha");
//        e.setD(d);
//        em.persist(e);
//
//        d.getEmp().add(e);

        //fetching dept using emp

        Employe e = em.find(Employe.class, 100);
        if(e != null && e.getD() != null){
            Department d = e.getD();
            System.out.println(e.getName() + " " +  d);
        }


        t.commit();
        em.close();
        emf.close();


    }
}
