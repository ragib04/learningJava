package com.mapping;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Driver {
    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("teacher-persistence-unit");
        EntityManager em = emf.createEntityManager();

        // ==================== CREATE ====================
        Engine engine = new Engine(206, "EV", 2000);
        Car car = new Car(106, "DavidPutra", engine);

        em.getTransaction().begin();
        em.persist(engine);
        em.persist(car);
        em.getTransaction().commit();

        System.out.println("Car and engine created");

        // ==================== READ ====================,
        Car readCar = em.find(Car.class, 106);

        if (readCar != null) {
            System.out.println("Car ID: " + readCar.getCid());
            System.out.println("Car Name: " + readCar.getName());

            Engine readEngine = readCar.getEngine();

            if (readEngine != null) {
                System.out.println("Engine ID: " + readEngine.getEid());
                System.out.println("Engine Type: " + readEngine.getType());
                System.out.println("Engine CC: " + readEngine.getCc());
            }
        }

        // ==================== UPDATE ====================
//        em.getTransaction().begin();
//
//        Car car102 = em.find(Car.class, 102);
//        Car car103 = em.find(Car.class, 103);
//        Engine engine202 = em.find(Engine.class, 202);
//        Engine engine203 = em.find(Engine.class, 203);
//
//        car102.setEngine(null);
//        car103.setEngine(null);
//        em.flush();
//
//        car102.setEngine(engine203);
//        car103.setEngine(engine202);
//
//        em.getTransaction().commit();
//        System.out.println("Engines updated");

        // ==================== DELETE ENGINE ====================
//        em.getTransaction().begin();
//
//        Car car102AfterUpdate = em.find(Car.class, 102);
//        Engine engine201 = em.find(Engine.class, 201);
//
//        car102AfterUpdate.setEngine(null);
//        em.remove(engine201);
//
//        em.getTransaction().commit();
//        System.out.println("Engine deleted");

        // ==================== DELETE CAR ====================
        em.getTransaction().begin();

        Car carToDelete = em.find(Car.class, 105);
        if(carToDelete != null) {
            em.remove(carToDelete);
            em.getTransaction().commit();
            System.out.println("Car deleted");
        } else {
            System.out.println("Car not found for deletion");
        }



        System.out.println("Car deleted");

        em.close();
        emf.close();
    }
}