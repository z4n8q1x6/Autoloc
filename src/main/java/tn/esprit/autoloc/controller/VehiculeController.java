package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeRecherche;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @GetMapping("/afficherToutesVehicules")
    public List<Vehicule> listVehicules() {
        return vehiculeService.getAllVehicule();
    }

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @GetMapping("/afficherVehicule/{id}")
    public Vehicule afficherVehicule(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @DeleteMapping("/supprimerVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule,
                                       @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule,
                                          @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/parMarque")
    public List<VehiculeRecherche> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/parCategorie")
    public List<VehiculeRecherche> rechercherParCategorie(
            @RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/disponibles")
    public List<VehiculeRecherche> rechercherDisponibles() {
        return vehiculeService.rechercherDisponibles();
    }

    @GetMapping("/parMarqueContenant")
    public List<VehiculeRecherche> rechercherParMarqueContenant(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueContenant(marque);
    }

    @GetMapping("/parPrefixeModele")
    public List<VehiculeRecherche> rechercherParPrefixeModele(@RequestParam String modele) {
        return vehiculeService.rechercherParPrefixeModele(modele);
    }

    @GetMapping("/tarifSuperieurA100")
    public List<VehiculeRecherche> rechercherTarifSuperieurA100() {
        return vehiculeService.rechercherTarifSuperieurA100();
    }

    @GetMapping("/tarifInferieurA50")
    public List<VehiculeRecherche> rechercherTarifInferieurA50() {
        return vehiculeService.rechercherTarifInferieurA50();
    }

    @GetMapping("/tarifAuMoins80")
    public List<VehiculeRecherche> rechercherTarifAuMoins80() {
        return vehiculeService.rechercherTarifAuMoins80();
    }

    @GetMapping("/disponiblesParMarque")
    public List<VehiculeRecherche> rechercherDisponiblesParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherDisponiblesParMarque(marque);
    }

    @GetMapping("/suvOuBerline")
    public List<VehiculeRecherche> rechercherSuvOuBerline() {
        return vehiculeService.rechercherSuvOuBerline();
    }

    @GetMapping("/parMarqueEtTarifInferieurA100")
    public List<VehiculeRecherche> rechercherParMarqueEtTarifInferieurA100(
            @RequestParam String marque) {
        return vehiculeService.rechercherParMarqueEtTarifInferieurA100(marque);
    }

    @GetMapping("/disponiblesParTarifCroissant")
    public List<VehiculeRecherche> rechercherDisponiblesParTarifCroissant() {
        return vehiculeService.rechercherDisponiblesParTarifCroissant();
    }

    @GetMapping("/parTarifDecroissant")
    public List<VehiculeRecherche> rechercherParTarifDecroissant() {
        return vehiculeService.rechercherParTarifDecroissant();
    }

    @GetMapping("/parAgence/{idAgence}")
    public List<VehiculeRecherche> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
