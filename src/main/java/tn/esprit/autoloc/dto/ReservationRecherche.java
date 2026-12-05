package tn.esprit.autoloc.dto;

import java.time.LocalDate;
import tn.esprit.autoloc.domain.StatutReservation;

public record ReservationRecherche(
        Long idReservation, LocalDate dateDebut, LocalDate dateFin, StatutReservation statut
) {
}
