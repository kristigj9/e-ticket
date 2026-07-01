package org.internship.services;

import jakarta.persistence.EntityManager;
import org.internship.entity.Police;
import org.internship.repository.PoliceRepo;

public class PoliceService {

    public static void createPolice(EntityManager em, Police police) {
        PoliceRepo.create(em, police);
    }

    public static Police findPoliceById(EntityManager em, Long id) {
        return PoliceRepo.findById(em, id);
    }
}