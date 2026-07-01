package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Vehicle;

import java.util.List;

public class VehicleRepo {

    public static void create(EntityManager em, Vehicle vehicle) {
        em.getTransaction().begin();
        em.persist(vehicle);
        em.getTransaction().commit();
    }

    public static Vehicle findById(EntityManager em, Long id) {
        return em.find(Vehicle.class, id);
    }

    public static List<Vehicle> findAll(EntityManager em) {
        return em.createQuery("FROM Vehicle", Vehicle.class).getResultList();
    }

    public static void update(EntityManager em, Vehicle vehicle) {
        em.getTransaction().begin();
        em.merge(vehicle);
        em.getTransaction().commit();
    }

    public static void delete(EntityManager em, Long id) {

        Vehicle vehicle = em.find(Vehicle.class, id);

        if (vehicle != null) {
            em.getTransaction().begin();
            em.remove(vehicle);
            em.getTransaction().commit();
        }
    }
}