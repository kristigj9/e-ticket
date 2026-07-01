package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Police;

import java.util.List;

public class PoliceRepo {

    public static void create(EntityManager em, Police police) {
        em.getTransaction().begin();
        em.persist(police);
        em.getTransaction().commit();
    }

    public static Police findById(EntityManager em, Long id) {
        return em.find(Police.class, id);
    }

    public static List<Police> findAll(EntityManager em) {
        return em.createQuery("FROM Police", Police.class).getResultList();
    }

    public static void update(EntityManager em, Police police) {
        em.getTransaction().begin();
        em.merge(police);
        em.getTransaction().commit();
    }

    public static void delete(EntityManager em, Long id) {

        Police police = em.find(Police.class, id);

        if (police != null) {
            em.getTransaction().begin();
            em.remove(police);
            em.getTransaction().commit();
        }
    }
}