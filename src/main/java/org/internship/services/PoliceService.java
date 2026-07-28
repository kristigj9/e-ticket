package org.internship.services;

import org.internship.entity.Police;
import org.internship.repository.PoliceRepo;

import java.util.List;

public class PoliceService {

    private final PoliceRepo policeRepo;

    public PoliceService(PoliceRepo policeRepo) {
        this.policeRepo = policeRepo;
    }

    public void createPolice(Police police) {
        policeRepo.create(police);
        System.out.println("Police created successfully.");
    }

    public Police findPoliceById(Long id) {
        return policeRepo.findById(id);
    }

    public List<Police> getAllPolice() {
        return policeRepo.findAll();
    }

    public void updatePolice(Police police) {
        policeRepo.update(police);
        System.out.println("Police updated successfully.");
    }

    public void deletePolice(Long id) {
        Police police = policeRepo.findById(id);

        if (police == null) {
            System.out.println("Police not found.");
            return;
        }

        policeRepo.delete(id);
        System.out.println("Police deleted successfully.");
    }
}