package org.internship.services;

import jakarta.persistence.EntityManager;
import org.internship.entity.Citizen;
import org.internship.repository.CitizensRepo;

public class CitizenService {

    public static void createCitizen(EntityManager em, Citizen citizen) {
        CitizensRepo.create(em, citizen);
    }

    public static Citizen findCitizenById(EntityManager em, Long id) {
        return CitizensRepo.findById(em, id);
    }
}