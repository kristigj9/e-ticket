package org.internship;

import jakarta.persistence.EntityManager;
import org.internship.entity.*;
import org.internship.repository.*;
import org.internship.services.*;
import org.internship.util.HibernateUtil;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManager em = HibernateUtil.getEntityManager();

        CitizensRepo citizensRepo = new CitizensRepo(em);
        VehicleRepo vehicleRepo = new VehicleRepo(em);
        PoliceRepo policeRepo = new PoliceRepo(em);
        FinesRepo finesRepo = new FinesRepo(em);
        UserRepo userRepo = new UserRepo(em);

        CitizenService citizenService =
                new CitizenService(citizensRepo);

        VehicleService vehicleService =
                new VehicleService(vehicleRepo, citizensRepo);

        PoliceService policeService =
                new PoliceService(policeRepo);

        UserService userService =
                new UserService(userRepo);

        FinesService finesService =
                new FinesService(
                        finesRepo,
                        citizensRepo,
                        vehicleRepo,
                        policeRepo
                );

        try {

            // ===============================
            // 1. Create users
            // ===============================

            User user1 = new User();
            user1.setUsername("police1");
            user1.setPassword("1234");
            user1.setRole(Role.POLICE);

            User user2 = new User();
            user2.setUsername("police2");
            user2.setPassword("1234");
            user2.setRole(Role.POLICE);

            User user3 = new User();
            user3.setUsername("citizen1");
            user3.setPassword("1234");
            user3.setRole(Role.CITIZEN);

            User user4 = new User();
            user4.setUsername("citizen2");
            user4.setPassword("1234");
            user4.setRole(Role.CITIZEN);

            userService.createUser(user1);
            userService.createUser(user2);
            userService.createUser(user3);
            userService.createUser(user4);

            // ===============================
            // 2. Create police officers
            // ===============================

            Police police1 = new Police();
            police1.setFullName("John Smith");
            police1.setBadgeNumber("P001");
            police1.setRank("Inspector");
            police1.setUser(user1);

            Police police2 = new Police();
            police2.setFullName("Anna Brown");
            police2.setBadgeNumber("P002");
            police2.setRank("Officer");
            police2.setUser(user2);

            policeService.createPolice(police1);
            policeService.createPolice(police2);

            // ===============================
            // 3. Create citizens
            // ===============================

            Citizen citizen1 = new Citizen();
            citizen1.setFullName("Arben Hoxha");
            citizen1.setPersonalNumber("111111111");
            citizen1.setAddress("Tirane");
            citizen1.setUser(user3);

            Citizen citizen2 = new Citizen();
            citizen2.setFullName("Elira Dervishi");
            citizen2.setPersonalNumber("222222222");
            citizen2.setAddress("Durres");
            citizen2.setUser(user4);

            Citizen citizen3 = new Citizen();
            citizen3.setFullName("Bledi Kola");
            citizen3.setPersonalNumber("333333333");
            citizen3.setAddress("Vlore");

            citizenService.createCitizen(citizen1);
            citizenService.createCitizen(citizen2);
            citizenService.createCitizen(citizen3);

            // ===============================
            // 4. Register vehicles
            // ===============================

            Vehicle vehicle1 = new Vehicle();
            vehicle1.setBrand("Mercedes");
            vehicle1.setModel("C220");
            vehicle1.setPlateNumber("AA111AA");

            Vehicle vehicle2 = new Vehicle();
            vehicle2.setBrand("BMW");
            vehicle2.setModel("X5");
            vehicle2.setPlateNumber("BB222BB");

            Vehicle vehicle3 = new Vehicle();
            vehicle3.setBrand("Audi");
            vehicle3.setModel("A6");
            vehicle3.setPlateNumber("CC333CC");

            vehicleService.registerVehicle(citizen1.getId(), vehicle1);
            vehicleService.registerVehicle(citizen2.getId(), vehicle2);
            vehicleService.registerVehicle(citizen3.getId(), vehicle3);

            // ===============================
            // 5. Create fines
            // ===============================

            finesService.createFine(
                    citizen1.getId(),
                    vehicle1.getId(),
                    police1.getId(),
                    "Speeding",
                    5000.0
            );

            finesService.createFine(
                    citizen2.getId(),
                    vehicle2.getId(),
                    police2.getId(),
                    "No Seat Belt",
                    3000.0
            );

            finesService.createFine(
                    citizen3.getId(),
                    vehicle3.getId(),
                    police1.getId(),
                    "Wrong Parking",
                    2000.0
            );

            // ===============================
            // 6. Print all fines
            // ===============================

            System.out.println("\n===== ALL FINES =====");

            printFines(finesService.getAllFines());

            // ===============================
            // 7. Search by citizen
            // ===============================

            System.out.println("\n===== FINES OF CITIZEN 1 =====");

            printFines(
                    finesService.getFinesByCitizen(citizen1.getId())
            );

            // ===============================
            // 8. Search by plate number
            // ===============================

            System.out.println("\n===== SEARCH BY PLATE =====");

            printFines(
                    finesService.getFinesByPlateNumber("AA111AA")
            );

            // ===============================
            // 9. Update reason
            // ===============================

            System.out.println("\n===== UPDATE REASON =====");

            Fines firstFine = finesService.getAllFines().get(0);

            finesService.updateReason(
                    firstFine.getId(),
                    "Dangerous speeding"
            );

            // ===============================
            // 10. Pay fine
            // ===============================

            System.out.println("\n===== PAY FINE =====");

            finesService.payFine(firstFine.getId());

            // ===============================
            // 11. Try to pay again
            // ===============================

            System.out.println("\n===== PAY AGAIN =====");

            finesService.payFine(firstFine.getId());

            // ===============================
            // 12. Cancel unpaid fine
            // ===============================

            System.out.println("\n===== CANCEL FINE =====");

            List<Fines> allFines = finesService.getAllFines();

            if (allFines.size() > 1) {
                Fines secondFine = allFines.get(1);
                finesService.cancelFine(secondFine.getId());

                // ===============================
                // 13. Try to pay cancelled fine
                // ===============================

                System.out.println("\n===== PAY CANCELLED FINE =====");

                finesService.payFine(secondFine.getId());
            }

            // ===============================
            // 14. Print final status
            // ===============================

            System.out.println("\n===== FINAL STATUS =====");

            printFines(finesService.getAllFines());

        } finally {

            if (em.isOpen()) {
                em.close();
            }

            HibernateUtil.close();

            System.out.println("\nHibernate closed.");
        }
    }

    private static void printFines(List<Fines> fines) {

        if (fines == null || fines.isEmpty()) {
            System.out.println("No fines found.");
            return;
        }

        for (Fines fine : fines) {
            System.out.println(
                    "Fine ID: " + fine.getId()
                            + ", Citizen: " + fine.getCitizen().getFullName()
                            + ", Plate: " + fine.getVehicle().getPlateNumber()
                            + ", Reason: " + fine.getReason()
                            + ", Amount: " + fine.getAmount()
                            + ", Status: " + fine.getStatus()
            );
        }
    }
}