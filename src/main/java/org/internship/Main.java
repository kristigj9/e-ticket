package org.internship;

import jakarta.persistence.EntityManager;
import org.internship.entity.*;
import org.internship.services.*;
import org.internship.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {

        EntityManager em = HibernateUtil.getEntityManager();

        try {

            // ===============================
            // 1. Create two police officers
            // ===============================

            User user1 = new User();
            user1.setUsername("police1");
            user1.setPassword("1234");
            user1.setRole(Role.POLICE);

            User user2 = new User();
            user2.setUsername("police2");
            user2.setPassword("1234");
            user2.setRole(Role.POLICE);

            UserService.createUser(em, user1);
            UserService.createUser(em, user2);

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

            PoliceService.createPolice(em, police1);
            PoliceService.createPolice(em, police2);

            // ===============================
            // 2. Create three citizens
            // ===============================

            Citizen citizen1 = new Citizen();
            citizen1.setFullName("Arben Hoxha");
            citizen1.setPersonalNumber("111111111");
            citizen1.setAddress("Tirane");

            Citizen citizen2 = new Citizen();
            citizen2.setFullName("Elira Dervishi");
            citizen2.setPersonalNumber("222222222");
            citizen2.setAddress("Durres");

            Citizen citizen3 = new Citizen();
            citizen3.setFullName("Bledi Kola");
            citizen3.setPersonalNumber("333333333");
            citizen3.setAddress("Vlore");

            CitizenService.createCitizen(em, citizen1);
            CitizenService.createCitizen(em, citizen2);
            CitizenService.createCitizen(em, citizen3);

            // ===============================
            // 3. Register vehicles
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

            VehicleService.registerVehicle(em, citizen1.getId(), vehicle1);
            VehicleService.registerVehicle(em, citizen2.getId(), vehicle2);
            VehicleService.registerVehicle(em, citizen3.getId(), vehicle3);

            // ===============================
            // 4. Create fines
            // ===============================

            FinesService.createFine(
                    em,
                    citizen1.getId(),
                    vehicle1.getId(),
                    police1.getId(),
                    "Speeding",
                    5000.0
            );

            FinesService.createFine(
                    em,
                    citizen2.getId(),
                    vehicle2.getId(),
                    police2.getId(),
                    "No Seat Belt",
                    3000.0
            );

            FinesService.createFine(
                    em,
                    citizen3.getId(),
                    vehicle3.getId(),
                    police1.getId(),
                    "Wrong Parking",
                    2000.0
            );

            // ===============================
            // 5. Print all fines
            // ===============================

            System.out.println("\n===== ALL FINES =====");
            FinesService.printAllFines(em);

            // ===============================
            // 6. Search by citizen
            // ===============================

            System.out.println("\n===== FINES OF CITIZEN 1 =====");
            FinesService.findByCitizen(em, citizen1.getId());

            // ===============================
            // 7. Search by plate number
            // ===============================

            System.out.println("\n===== SEARCH BY PLATE =====");
            FinesService.findByPlateNumber(em, "AA111AA");

            // ===============================
            // 8. Update reason
            // ===============================

            System.out.println("\n===== UPDATE REASON =====");
            FinesService.updateReason(em, 1L, "Dangerous speeding");

            // ===============================
            // 9. Pay fine
            // ===============================

            System.out.println("\n===== PAY FINE =====");
            FinesService.payFine(em, 1L);

            // ===============================
            // 10. Try to pay again
            // ===============================

            System.out.println("\n===== PAY AGAIN =====");
            FinesService.payFine(em, 1L);

            // ===============================
            // 11. Cancel unpaid fine
            // ===============================

            System.out.println("\n===== CANCEL FINE =====");
            FinesService.cancelFine(em, 2L);

            // ===============================
            // 12. Try to pay cancelled fine
            // ===============================

            System.out.println("\n===== PAY CANCELLED FINE =====");
            FinesService.payFine(em, 2L);

            // ===============================
            // 13. Print final status
            // ===============================

            System.out.println("\n===== FINAL STATUS =====");
            FinesService.printAllFines(em);

        } finally {

            em.close();
            HibernateUtil.close();

            System.out.println("\nHibernate closed.");
        }
    }
}