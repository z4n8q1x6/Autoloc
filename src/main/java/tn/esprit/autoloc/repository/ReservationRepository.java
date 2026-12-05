package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRecherche;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    List<ReservationRecherche> findByDateDebutAfter(LocalDate date);

    List<ReservationRecherche> findByDateFinBefore(LocalDate date);
}
