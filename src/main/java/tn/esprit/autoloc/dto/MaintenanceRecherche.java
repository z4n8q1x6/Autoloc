package tn.esprit.autoloc.dto;

import java.time.LocalDate;

public record MaintenanceRecherche(
        Long idMaintenance, LocalDate dateDebut, LocalDate dateFin, String description
) {
}
