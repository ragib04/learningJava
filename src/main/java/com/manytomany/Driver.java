package com.manytomany;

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
//        Subject s1 = new Subject();
//        s1.setId(1);
//        s1.setNamel("Java");
//        s1.setDuration("3 Months");
//
//        Subject s2 = new Subject();
//        s2.setId(2);
//        s2.setNamel("Js");
//        s2.setDuration("1 months");
//
//        Subject s3 = new Subject();
//        s3.setId(3);
//        s3.setNamel("SQL");
//        s3.setDuration("1 Month");
//
//        Student ss1 = new Student();
//        ss1.setId(100);
//        ss1.setAge(21);
//        ss1.setName("Rohan");
//        List<Subject> sub = new ArrayList<>();
//        sub.add(s1);
//        sub.add(s2);
//
//        ss1.setSub(sub);
//
//        em.persist(s1);
//        em.persist(s2);
//        em.persist(s3);
//        em.persist(ss1);


//adding new sub to existing student
//Student s = em.find(Student.class, 100);
//Subject sub = new Subject();
//sub.setId(4);
//sub.setNamel("Python");
//sub.setDuration("3 month");
//em.persist(sub);
//s.getSub().add(sub);



//for existing student add the existing sub
//        Student s = em.find(Student.class, 100);
//        Subject sub = em.find(Subject.class, 3);
//        s.getSub().add(sub);




//create new student with existing sub
        Student s = new Student();
        s.setId(101);
        s.setName("Alice");
        s.setAge(24);
        Subject sub = em.find(Subject.class, 1);
        List<Subject> subjects = new ArrayList<>();
        subjects.add(sub);
        s.setSub(subjects);
        em.persist(s);

/*
//remove particular sub from existing student
*/

        //
t.commit();
em.close();
emf.close();



    }
}
