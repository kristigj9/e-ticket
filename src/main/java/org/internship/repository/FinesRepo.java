package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Fines;

import java.util.List;

public class FinesRepo {

    public static void create(EntityManager em, Fines fine) {
        em.getTransaction().begin();
        em.persist(fine);
        em.getTransaction().commit();
    }

    public static Fines findById(EntityManager em, Long id) {
        return em.find(Fines.class, id);
    }

    public static List<Fines> findAll(EntityManager em) {
        return em.createQuery("FROM Fines", Fines.class).getResultList();
    }

    public static void update(EntityManager em, Fines fine) {
        em.getTransaction().begin();
        em.merge(fine);
        em.getTransaction().commit();
    }

    public static void delete(EntityManager em, Long id) {

        Fines fine = em.find(Fines.class, id);

        if (fine != null) {
            em.getTransaction().begin();
            em.remove(fine);
            em.getTransaction().commit();
        }
    }
}