package org.internship.services;

import jakarta.persistence.EntityManager;
import org.internship.entity.*;
import org.internship.repository.*;

import java.time.LocalDate;
import java.util.List;

public class FinesService {

    public static void createFine(EntityManager em,
                                  Long citizenId,
                                  Long vehicleId,
                                  Long policeId,
                                  String reason,
                                  Double amount) {

        Citizen citizen = CitizensRepo.findById(em, citizenId);
        Vehicle vehicle = VehicleRepo.findById(em, vehicleId);
        Police police = PoliceRepo.findById(em, policeId);

        if (citizen == null || vehicle == null || police == null) {
            System.out.println("Citizen, vehicle or police not found!");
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

        FinesRepo.create(em, fine);

        System.out.println("Fine created successfully.");
    }

    public static void payFine(EntityManager em, Long fineId) {
        Fines fine = FinesRepo.findById(em, fineId);

        if (fine == null) {
            System.out.println("Fine not found!");
            return;
        }

        if (fine.getStatus() == FineStatus.PAID) {
            System.out.println("This fine is already paid.");
            return;

        }

        if (fine.getStatus() == FineStatus.CANCELLED) {
            System.out.println("This fine is cancelled and cannot be paid.");
            return;
        }

        fine.setStatus(FineStatus.PAID);
        FinesRepo.update(em, fine);

        System.out.println("Fine paid successfully.");
    }

    public static void cancelFine(EntityManager em, Long fineId) {
        Fines fine = FinesRepo.findById(em, fineId);

        if (fine == null) {
            System.out.println("Fine not found!");
            return;
        }

        if (fine.getStatus() == FineStatus.PAID) {
            System.out.println("Paid fine cannot be cancelled.");
            return;
        }

        fine.setStatus(FineStatus.CANCELLED);
        FinesRepo.update(em, fine);

        System.out.println("Fine cancelled successfully.");
    }

    public static void printAllFines(EntityManager em) {
        List<Fines> fines = FinesRepo.findAll(em);

        for (Fines fine : fines) {
            System.out.println(
                    "Fine ID: " + fine.getId() +
                            ", Citizen: " + fine.getCitizen().getFullName() +
                            ", Plate: " + fine.getVehicle().getPlateNumber() +
                            ", Reason: " + fine.getReason() +
                            ", Amount: " + fine.getAmount() +
                            ", Status: " + fine.getStatus()
            );
        }
    }

    public static void findByCitizen(EntityManager em, Long citizenId) {
        for (Fines fine : FinesRepo.findAll(em)) {
            if (fine.getCitizen().getId().equals(citizenId)) {
                System.out.println(
                        "ID: " + fine.getId() +
                                ", Reason: " + fine.getReason() +
                                ", Amount: " + fine.getAmount() +
                                ", Status: " + fine.getStatus()
                );
            }
        }
    }

    public static void findByPlateNumber(EntityManager em, String plateNumber) {
        for (Fines fine : FinesRepo.findAll(em)) {
            if (fine.getVehicle().getPlateNumber().equalsIgnoreCase(plateNumber)) {
                System.out.println(
                        "ID: " + fine.getId() +
                                ", Plate: " + fine.getVehicle().getPlateNumber() +
                                ", Reason: " + fine.getReason() +
                                ", Amount: " + fine.getAmount() +
                                ", Status: " + fine.getStatus()
                );
            }
        }
    }
    public static void updateReason(EntityManager em, Long fineId, String newReason) {
        Fines fine = FinesRepo.findById(em, fineId);

        if (fine == null) {
            System.out.println("Fine not found!");
            return;
        }

        fine.setReason(newReason);
        FinesRepo.update(em, fine);

        System.out.println("Fine reason updated successfully.");
    }
}