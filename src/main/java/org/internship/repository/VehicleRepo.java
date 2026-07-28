package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Vehicle;

import java.util.List;

public class VehicleRepo {

    private final EntityManager em;

    public VehicleRepo(EntityManager em) {
        this.em = em;
    }

    public void create(Vehicle vehicle) {
        em.getTransaction().begin();
        em.persist(vehicle);
        em.getTransaction().commit();
    }

    public Vehicle findById(Long id) {
        return em.find(Vehicle.class, id);
    }

    public List<Vehicle> findAll() {
        return em.createQuery("FROM Vehicle", Vehicle.class).getResultList();
    }

    public void update(Vehicle vehicle) {
        em.getTransaction().begin();
        em.merge(vehicle);
        em.getTransaction().commit();
    }

    public void delete(Long id) {
        Vehicle vehicle = findById(id);

        if (vehicle != null) {
            em.getTransaction().begin();
            em.remove(vehicle);
            em.getTransaction().commit();
        }
    }
}