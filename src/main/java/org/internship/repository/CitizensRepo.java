package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Citizen;

import java.util.List;

public class CitizensRepo {

    public static void create(EntityManager em, Citizen citizen) {
        em.getTransaction().begin();
        em.persist(citizen);
        em.getTransaction().commit();
    }

    public static Citizen findById(EntityManager em, Long id) {
        return em.find(Citizen.class, id);
    }

    public static List<Citizen> findAll(EntityManager em) {
        return em.createQuery("FROM Citizen", Citizen.class).getResultList();
    }

    public static void update(EntityManager em, Citizen citizen) {
        em.getTransaction().begin();
        em.merge(citizen);
        em.getTransaction().commit();
    }

    public static void delete(EntityManager em, Long id) {
        Citizen citizen = em.find(Citizen.class, id);

        if (citizen != null) {
            em.getTransaction().begin();
            em.remove(citizen);
            em.getTransaction().commit();
        }
    }
}