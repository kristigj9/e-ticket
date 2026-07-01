package org.internship.services;

import jakarta.persistence.EntityManager;
import org.internship.entity.Citizen;
import org.internship.entity.Vehicle;
import org.internship.repository.CitizensRepo;
import org.internship.repository.VehicleRepo;

public class VehicleService {

    public static void registerVehicle(EntityManager em, Long citizenId, Vehicle vehicle) {
        Citizen citizen = CitizensRepo.findById(em, citizenId);

        if (citizen == null) {
            System.out.println("Citizen not found!");
            return;
        }

        vehicle.setCitizen(citizen);
        VehicleRepo.create(em, vehicle);

        System.out.println("Vehicle registered successfully.");
    }
}