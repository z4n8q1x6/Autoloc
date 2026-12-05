package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeRecherche;

import java.util.List;

public interface IVehiculeService {

    Vehicule getVehiculeById(Long id);

    Vehicule addVehicule(Vehicule vehicule);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAllVehicule();

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    void actualiserEtatVehicules();

    void genererRapportVehicules();

    List<VehiculeRecherche> rechercherParMarque(String marque);

    List<VehiculeRecherche> rechercherParCategorie(CategorieVehicule categorie);

    List<VehiculeRecherche> rechercherDisponibles();

    List<VehiculeRecherche> rechercherParMarqueContenant(String marque);

    List<VehiculeRecherche> rechercherParPrefixeModele(String modele);

    List<VehiculeRecherche> rechercherTarifSuperieurA100();

    List<VehiculeRecherche> rechercherTarifInferieurA50();

    List<VehiculeRecherche> rechercherTarifAuMoins80();

    List<VehiculeRecherche> rechercherDisponiblesParMarque(String marque);

    List<VehiculeRecherche> rechercherSuvOuBerline();

    List<VehiculeRecherche> rechercherParMarqueEtTarifInferieurA100(String marque);

    List<VehiculeRecherche> rechercherDisponiblesParTarifCroissant();

    List<VehiculeRecherche> rechercherParTarifDecroissant();

    List<VehiculeRecherche> getVehiculesByAgence(Long idAgence);
}
