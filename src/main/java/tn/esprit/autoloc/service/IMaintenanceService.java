package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceRecherche;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {

    Maintenance addMaintenance(Maintenance maintenance);

    Maintenance updateMaintenance(Maintenance maintenance);

    void deleteMaintenance(Long id);

    Maintenance getMaintenanceById(Long id);

    List<Maintenance> getAllMaintenances();

    List<MaintenanceRecherche> rechercherFinEntre(LocalDate du, LocalDate au);
}
