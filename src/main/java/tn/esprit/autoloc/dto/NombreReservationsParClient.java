package tn.esprit.autoloc.dto;

public record NombreReservationsParClient(
        Long idClient, String nom, String prenom, Long nombreReservations
) {
}
