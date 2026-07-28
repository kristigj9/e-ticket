package org.internship.services;

import org.internship.entity.Citizen;
import org.internship.repository.CitizensRepo;

import java.util.List;

public class CitizenService {

    private final CitizensRepo citizensRepo;

    public CitizenService(CitizensRepo citizensRepo) {
        this.citizensRepo = citizensRepo;
    }

    public void createCitizen(Citizen citizen) {
        citizensRepo.create(citizen);
        System.out.println("Citizen created successfully.");
    }

    public Citizen findCitizenById(Long id) {
        return citizensRepo.findById(id);
    }

    public List<Citizen> getAllCitizens() {
        return citizensRepo.findAll();
    }

    public void updateCitizen(Citizen citizen) {
        citizensRepo.update(citizen);
        System.out.println("Citizen updated successfully.");
    }

    public void deleteCitizen(Long id) {
        Citizen citizen = citizensRepo.findById(id);

        if (citizen == null) {
            System.out.println("Citizen not found.");
            return;
        }

        citizensRepo.delete(id);
        System.out.println("Citizen deleted successfully.");
    }
}