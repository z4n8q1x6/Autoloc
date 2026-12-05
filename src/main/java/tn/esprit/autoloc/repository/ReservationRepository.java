package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationRecherche;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    List<ReservationRecherche> findByDateDebutAfter(LocalDate date);

    List<ReservationRecherche> findByDateFinBefore(LocalDate date);

    @Query("""
            select r from Reservation r
            where r.client.idClient = :idClient
            order by r.idReservation
            """)
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);
}
