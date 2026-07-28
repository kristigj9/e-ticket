package org.internship.services;

import org.internship.entity.Citizen;
import org.internship.entity.Vehicle;
import org.internship.repository.CitizensRepo;
import org.internship.repository.VehicleRepo;

import java.util.List;

public class VehicleService {

    private final VehicleRepo vehicleRepo;
    private final CitizensRepo citizensRepo;

    public VehicleService(VehicleRepo vehicleRepo,
                          CitizensRepo citizensRepo) {
        this.vehicleRepo = vehicleRepo;
        this.citizensRepo = citizensRepo;
    }

    public void registerVehicle(Long citizenId, Vehicle vehicle) {
        Citizen citizen = citizensRepo.findById(citizenId);

        if (citizen == null) {
            System.out.println("Citizen not found.");
            return;
        }

        vehicle.setCitizen(citizen);
        vehicleRepo.create(vehicle);

        System.out.println("Vehicle registered successfully.");
    }

    public Vehicle findVehicleById(Long id) {
        return vehicleRepo.findById(id);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepo.findAll();
    }

    public void updateVehicle(Vehicle vehicle) {
        vehicleRepo.update(vehicle);
        System.out.println("Vehicle updated successfully.");
    }

    public void deleteVehicle(Long id) {
        Vehicle vehicle = vehicleRepo.findById(id);

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        vehicleRepo.delete(id);
        System.out.println("Vehicle deleted successfully.");
    }
}