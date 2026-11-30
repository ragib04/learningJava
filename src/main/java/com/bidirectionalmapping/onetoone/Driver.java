package com.bidirectionalmapping.onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.transaction.Transaction;

public class Driver {
    public static void main(String[] args){
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("teacher-persistence-unit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();

        t.begin();
//insert
//        Car c = new Car();
//        c.setId(1);
//        c.setName("Alto");
//
//        Engine ee = new Engine();
//        ee.setId(100);
//        ee.setCc(1200);
//        ee.setType("petrol");
//
//
//        c.setE(ee);  // owning side; this side stores the foreign key
//ee.setC(c);  // inverse side; keeps the Java objects in sync
//
//em.persist(c);
//em.persist(ee);

        Car c = em.find(Car.class, 1);
        Engine e = c.getE();
        c.setE(null);
        e.setC(null);

        em.flush();

        Car c1 = new Car();

        c1.setId(2);
        c1.setName("BMW");
        c1.setE(e);

        e.setC(c1);
        em.persist(c1);


        t.commit();
        em.close();
        emf.close();

    }
}
