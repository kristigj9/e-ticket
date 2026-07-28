package org.internship.services;

import org.internship.entity.Citizen;
import org.internship.entity.FineStatus;
import org.internship.entity.Fines;
import org.internship.entity.Police;
import org.internship.entity.Vehicle;
import org.internship.repository.CitizensRepo;
import org.internship.repository.FinesRepo;
import org.internship.repository.PoliceRepo;
import org.internship.repository.VehicleRepo;

import java.time.LocalDate;
import java.util.List;

public class FinesService {

    private final FinesRepo finesRepo;
    private final CitizensRepo citizensRepo;
    private final VehicleRepo vehicleRepo;
    private final PoliceRepo policeRepo;

    public FinesService(FinesRepo finesRepo,
                        CitizensRepo citizensRepo,
                        VehicleRepo vehicleRepo,
                        PoliceRepo policeRepo) {

        this.finesRepo = finesRepo;
        this.citizensRepo = citizensRepo;
        this.vehicleRepo = vehicleRepo;
        this.policeRepo = policeRepo;
    }

    public void createFine(Long citizenId,
                           Long vehicleId,
                           Long policeId,
                           String reason,
                           Double amount) {

        Citizen citizen = citizensRepo.findById(citizenId);
        Vehicle vehicle = vehicleRepo.findById(vehicleId);
        Police police = policeRepo.findById(policeId);

        if (citizen == null) {
            System.out.println("Citizen not found.");
            return;
        }

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        if (police == null) {
            System.out.println("Police not found.");
            return;
        }

        Fines fine = new Fines();
        fine.setCitizen(citizen);
        fine.setVehicle(vehicle);
        fine.setPolice(police);
        fine.setReason(reason);
        fine.setAmount(amount);
        fine.setFineDate(LocalDate.now());
        fine.setStatus(FineStatus.UNPAID);

        finesRepo.create(fine);

        System.out.println("Fine created successfully.");
    }

    public List<Fines> getAllFines() {
        return finesRepo.findAll();
    }

    public List<Fines> getFinesByCitizen(Long citizenId) {
        return finesRepo.findByCitizenId(citizenId);
    }

    public List<Fines> getFinesByPlateNumber(String plateNumber) {
        return finesRepo.findByPlateNumber(plateNumber);
    }

    public void payFine(Long fineId) {
        Fines fine = finesRepo.findById(fineId);

        if (fine == null) {
            System.out.println("Fine not found.");
            return;
        }

        if (fine.getStatus() == FineStatus.PAID) {
            System.out.println("Fine is already paid.");
            return;
        }

        if (fine.getStatus() == FineStatus.CANCELLED) {
            System.out.println("Cancelled fine cannot be paid.");
            return;
        }

        fine.setStatus(FineStatus.PAID);
        finesRepo.update(fine);

        System.out.println("Fine paid successfully.");
    }

    public void cancelFine(Long fineId) {
        Fines fine = finesRepo.findById(fineId);

        if (fine == null) {
            System.out.println("Fine not found.");
            return;
        }

        if (fine.getStatus() == FineStatus.PAID) {
            System.out.println("Paid fine cannot be cancelled.");
            return;
        }

        if (fine.getStatus() == FineStatus.CANCELLED) {
            System.out.println("Fine is already cancelled.");
            return;
        }

        fine.setStatus(FineStatus.CANCELLED);
        finesRepo.update(fine);

        System.out.println("Fine cancelled successfully.");
    }

    public void updateReason(Long fineId, String newReason) {
        Fines fine = finesRepo.findById(fineId);

        if (fine == null) {
            System.out.println("Fine not found.");
            return;
        }

        fine.setReason(newReason);
        finesRepo.update(fine);

        System.out.println("Fine reason updated successfully.");
    }

    public void deleteFine(Long fineId) {
        Fines fine = finesRepo.findById(fineId);

        if (fine == null) {
            System.out.println("Fine not found.");
            return;
        }

        finesRepo.delete(fineId);
        System.out.println("Fine deleted successfully.");
    }
}