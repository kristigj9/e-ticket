package org.internship.repository;


import jakarta.persistence.EntityManager;
import org.internship.entity.Police;

import java.util.List;

public class PoliceRepo {

    private final EntityManager em;

    public PoliceRepo(EntityManager em) {
        this.em = em;
    }

    public void create(Police police) {
        em.getTransaction().begin();
        em.persist(police);
        em.getTransaction().commit();
    }

    public Police findById(Long id) {
        return em.find(Police.class, id);
    }

    public List<Police> findAll() {
        return em.createQuery("FROM Police", Police.class).getResultList();
    }

    public void update(Police police) {
        em.getTransaction().begin();
        em.merge(police);
        em.getTransaction().commit();
    }

    public void delete(Long id) {

        Police police = findById(id);

        if (police != null) {
            em.getTransaction().begin();
            em.remove(police);
            em.getTransaction().commit();
        }
    }
}
