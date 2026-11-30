package com.mapping;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DriverUpdate {
    public static void main(String[] args) {
        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("teacher-persistence-unit");
        EntityManager em = factory.createEntityManager();
        em.getTransaction().begin();
        //c1 engine -> e2
        //c2 engine -> e1


        Car ca1 = em.find(Car.class, 102);
        Engine ee1 = em.find(Engine.class, 202);
        Car ca2 = em.find(Car.class, 103);
        Engine ee2 = em.find(Engine.class, 203);
        System.out.println("till this it is executed");
        if(ee1 != null && ca1 != null && ee2 != null && ca2 != null){
            ca2.setEngine(null);
            ca1.setEngine(null);
            //it will do not work because we have to remove the engine from the car first and then we can set the new engine to the car
            em.flush();
            ca1.setEngine(ee2);
            ca2.setEngine(ee1);
            em.getTransaction().commit();
            System.out.println("Engine updated");
        }
        else{
            em.getTransaction().rollback();
            System.out.println("not found");
        }


//        //updating engine of car
//         if(ee1 != null && ca1 != null){
//             ca1.setEngine(e1);
//             em.getTransaction().commit();
//             System.out.println("Engine updated");
//         }
//         else{
//             em.getTransaction().rollback();
//             System.out.println("not found");
//         }
//      //  read car and engine
//         Car c2 = em.find(Car.class, 102);
//         if(c2 != null){
//             System.out.println("Car id: " + c2.getCid());
//             System.out.println("Car name: " + c2.getName());
//             Engine e2 = c1.getEngine();
//             if(e2 != null){
//                 System.out.println("Engine id: " + e2.getEid());
//                 System.out.println("Engine type: " + e2.getType());
//                 System.out.println("Engine cc: " + e2.getCc());
//             }
//             else{
//                 System.out.println("Engine not found");
//             }
        // }

        em.close();
    }

}
