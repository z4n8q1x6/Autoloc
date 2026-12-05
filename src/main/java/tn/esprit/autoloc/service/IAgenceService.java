package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceRecherche;
import tn.esprit.autoloc.dto.NombreVehiculesParAgence;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);

    Agence modifierAgence(Agence agence);

    Agence afficherAgenceById(Long id);

    List<Agence> afficherAllAgences();

    void supprimerAgence(Long id);

    Agence ajouterAgenceEtAffecterVehicules(Agence agence);

    void suivreNombreAgences();

    List<AgenceRecherche> rechercherParSuffixeNom(String nom);

    List<NombreVehiculesParAgence> countVehiculesByAgence();
}
