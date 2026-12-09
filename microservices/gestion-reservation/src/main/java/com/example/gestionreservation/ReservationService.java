package com.example.gestionreservation;

import feign.FeignException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ReservationService {

    private final StudentClient studentClient;
    private final ReservationRepo reservationRepo;

    // Remplace @RequiredArgsConstructor de Lombok : Spring injecte les deux ici
    public ReservationService(StudentClient studentClient, ReservationRepo reservationRepo) {
        this.studentClient = studentClient;
        this.reservationRepo = reservationRepo;
    }

    public Reservation createReservation(Long studentId, String yearUniv, LocalDate startDate, LocalDate endDate) {
        // 1. Vérifier que l'étudiant existe, grâce à Feign
        Student student;
        try {
            student = studentClient.getStudentById(studentId);
        } catch (FeignException.NotFound e) {
            throw new StudentNotFoundException(studentId);
        }
        System.out.println("Student recu du MS candidat : " + student);

        // 2. Construire la réservation
        Reservation res = new Reservation(startDate, endDate, true, studentId);

        // 3. L'enregistrer
        return reservationRepo.save(res);
    }
}