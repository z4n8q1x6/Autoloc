package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRecherche;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation getReservationById(Long id);

    List<Reservation> getAllReservations();

    Reservation addReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    void deleteReservation(Long id);

    List<ReservationRecherche> rechercherDebutApres(LocalDate date);

    List<ReservationRecherche> rechercherFinAvant(LocalDate date);

    List<ReservationRecherche> getReservationsByClient(Long idClient);
}
