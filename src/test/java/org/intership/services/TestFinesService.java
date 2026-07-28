package org.intership.services;

import org.internship.entity.*;
import org.internship.repository.*;
import org.internship.services.FinesService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TestFinesService {

    private FinesRepo finesRepo;
    private CitizensRepo citizensRepo;
    private VehicleRepo vehicleRepo;
    private PoliceRepo policeRepo;

    private FinesService finesService;

    @BeforeEach
    void setUp() {

        finesRepo = mock(FinesRepo.class);
        citizensRepo = mock(CitizensRepo.class);
        vehicleRepo = mock(VehicleRepo.class);
        policeRepo = mock(PoliceRepo.class);

        finesService = new FinesService(
                finesRepo,
                citizensRepo,
                vehicleRepo,
                policeRepo
        );
    }

    @Test
    void createFineSuccessfully() {

        Citizen citizen = new Citizen();
        Vehicle vehicle = new Vehicle();
        Police police = new Police();

        when(citizensRepo.findById(1L)).thenReturn(citizen);
        when(vehicleRepo.findById(1L)).thenReturn(vehicle);
        when(policeRepo.findById(1L)).thenReturn(police);

        finesService.createFine(
                1L,
                1L,
                1L,
                "Speeding",
                5000.0
        );

        verify(finesRepo, times(1)).create(any(Fines.class));
    }

    @Test
    void payFineSuccessfully() {

        Fines fine = new Fines();
        fine.setStatus(FineStatus.UNPAID);

        when(finesRepo.findById(1L)).thenReturn(fine);

        finesService.payFine(1L);

        assertEquals(FineStatus.PAID, fine.getStatus());

        verify(finesRepo).update(fine);
    }

    @Test
    void cancelFineSuccessfully() {

        Fines fine = new Fines();
        fine.setStatus(FineStatus.UNPAID);

        when(finesRepo.findById(1L)).thenReturn(fine);

        finesService.cancelFine(1L);

        assertEquals(FineStatus.CANCELLED, fine.getStatus());

        verify(finesRepo).update(fine);
    }

    @Test
    void updateReasonSuccessfully() {

        Fines fine = new Fines();
        fine.setReason("Old");

        when(finesRepo.findById(1L)).thenReturn(fine);

        finesService.updateReason(1L, "New Reason");

        assertEquals("New Reason", fine.getReason());

        verify(finesRepo).update(fine);
    }

    @Test
    void getAllFines() {

        when(finesRepo.findAll()).thenReturn(List.of(new Fines()));

        List<Fines> fines = finesService.getAllFines();

        assertEquals(1, fines.size());

        verify(finesRepo).findAll();
    }

    @Test
    void getFinesByCitizen() {

        when(finesRepo.findByCitizenId(1L))
                .thenReturn(List.of(new Fines()));

        List<Fines> fines = finesService.getFinesByCitizen(1L);

        assertEquals(1, fines.size());

        verify(finesRepo).findByCitizenId(1L);
    }

    @Test
    void getFinesByPlateNumber() {

        when(finesRepo.findByPlateNumber("AA111AA"))
                .thenReturn(List.of(new Fines()));

        List<Fines> fines =
                finesService.getFinesByPlateNumber("AA111AA");

        assertEquals(1, fines.size());

        verify(finesRepo).findByPlateNumber("AA111AA");
    }
}
