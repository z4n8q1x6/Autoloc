package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRecherche;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor

public class IReservationServiceImp implements IReservationService{

    private final ReservationRepository reservationRepository;


    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<ReservationRecherche> rechercherDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<ReservationRecherche> rechercherFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    @Override
    public List<ReservationRecherche> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient).stream()
                .map(r -> new ReservationRecherche(r.getIdReservation(), r.getDateDebut(),
                        r.getDateFin(), r.getStatut()))
                .toList();
    }
}
