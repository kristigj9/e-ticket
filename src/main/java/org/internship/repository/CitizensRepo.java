package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Citizen;

import java.util.List;

public class CitizensRepo {

    private final EntityManager em;

    public CitizensRepo(EntityManager em) {
        this.em = em;
    }

    public void create(Citizen citizen) {
        em.getTransaction().begin();
        em.persist(citizen);
        em.getTransaction().commit();
    }

    public Citizen findById(Long id) {
        return em.find(Citizen.class, id);
    }

    public List<Citizen> findAll() {
        return em.createQuery("FROM Citizen", Citizen.class).getResultList();
    }

    public void update(Citizen citizen) {
        em.getTransaction().begin();
        em.merge(citizen);
        em.getTransaction().commit();
    }

    public void delete(Long id) {

        Citizen citizen = findById(id);

        if (citizen != null) {
            em.getTransaction().begin();
            em.remove(citizen);
            em.getTransaction().commit();
        }
    }
}