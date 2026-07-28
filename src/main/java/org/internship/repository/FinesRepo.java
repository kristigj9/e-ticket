package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.Fines;

import java.util.List;

public class FinesRepo {

    private final EntityManager em;

    public FinesRepo(EntityManager em) {
        this.em = em;
    }

    public void create(Fines fine) {
        em.getTransaction().begin();
        em.persist(fine);
        em.getTransaction().commit();
    }

    public Fines findById(Long id) {
        return em.find(Fines.class, id);
    }

    public List<Fines> findAll() {
        return em.createQuery("FROM Fines", Fines.class).getResultList();
    }

    public void update(Fines fine) {
        em.getTransaction().begin();
        em.merge(fine);
        em.getTransaction().commit();
    }

    public void delete(Long id) {

        Fines fine = findById(id);

        if (fine != null) {
            em.getTransaction().begin();
            em.remove(fine);
            em.getTransaction().commit();
        }
    }

    public List<Fines> findByCitizenId(Long citizenId) {
        return em.createQuery(
                        "SELECT f FROM Fines f " +
                                "WHERE f.citizen.id = :citizenId",
                        Fines.class
                )
                .setParameter("citizenId", citizenId)
                .getResultList();
    }

    public List<Fines> findByPlateNumber(String plateNumber) {
        return em.createQuery(
                        "SELECT f FROM Fines f " +
                                "WHERE LOWER(f.vehicle.plateNumber) = LOWER(:plateNumber)",
                        Fines.class
                )
                .setParameter("plateNumber", plateNumber)
                .getResultList();
    }

}