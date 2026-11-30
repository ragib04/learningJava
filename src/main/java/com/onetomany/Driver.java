package com.onetomany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import service.Employe;


import java.util.ArrayList;
import java.util.List;

public class Driver {

    public static void main(String[] args) {


        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("teacher-persistence-unit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();


//        Department d = new Department(3, "Sales");
//        Department d2 = new Department(4, "Customer Service");
//        Emp e1 = new Emp(3, "Ragib", 50000);
//        Emp e2 = new Emp(4, "Imran", 60000);

//        List<Emp> emps = new ArrayList<>();
//        List<Emp> empc = new ArrayList<>();
//
//        em.persist(d);
//        em.persist(d2);
//        emps.add(e1);
//        empc.add(e2);
//        d.setEmpList(emps);
//        d2.setEmpList(empc);
        //find department by id


//        Department d1 = em.find(Department.class, 3);
//        Department d2 = em.find(Department.class, 1);


        Emp e1 = new Emp(5, "ABC", 50000);
        Emp e2 = new Emp(6, "XYZ", 60000);
        Emp e3 = new Emp(10, "Alice", 50000);
        Emp e4 = new Emp(11, "Bob", 7000);
//        List<Emp> semp = new ArrayList<>();
//        List<Emp> ITemp = new ArrayList<>();
//
//        semp.add(e1);
//        ITemp.add(e2);
//        d1.setEmpList(semp);
//        d2.setEmpList(ITemp);

     //   d1.getEmpList().add(e4);


//updating Department
       // Department d = new Department(4, "Manager");
      //  Emp e = em.find(Emp.class, 11);
//        Department dept = em.find(Department.class, 3);
//        d.setId(104);
//        d.setName("Manager");
//        d.getEmpList().remove(e);
//        d.getEmpList().add(e);
//        em.persist(d);

//        Emp e = em.find(Emp.class, 11);
//        Department d = em.find(Department.class, 104);
//        d.getEmpList().remove(e);

        Department d = em.find(Department.class, 3);
        Emp e = em.find(Emp.class, 10);
        if(d != null){
            d.getEmpList().remove(e);
            System.out.println("data deleted");
        }
        else System.out.println("dept not found");



        
        em.getTransaction().commit();
        em.close();
        emf.close();
    }

}
