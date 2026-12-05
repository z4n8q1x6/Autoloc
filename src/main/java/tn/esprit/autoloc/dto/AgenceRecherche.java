package tn.esprit.autoloc.dto;

public record AgenceRecherche(
        Long idAgence, String nom, String ville, String adresse, String telephone
) {
}
