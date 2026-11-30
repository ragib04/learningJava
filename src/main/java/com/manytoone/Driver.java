package com.manytoone;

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
//        Dept d = new Dept();
//        d.setId(1);
//        d.setName("IT");
//
//
//        Employee e1 = new Employee();
//        e1.setId(1);=
//        e1.setName("Squareroot");
//        e1.setSal(100000);
//
//        Employee e2 = new Employee();
//        e2.setId(2);
//        e2.setName("Square");
//        e2.setSal(100000);
//
//    e1.setD(d);;
//    e2.setD(d);
//
//
//        em.persist(e1);
//        em.persist(e2);

        Employee e = em.find(Employee.class, 1);
        Dept d = new Dept();
        d.setId(2);
        d.setName("Acc");
        em.persist(d);

        e.setD(d);
        t.commit();
        em.close();
        emf.close();
    }
}
