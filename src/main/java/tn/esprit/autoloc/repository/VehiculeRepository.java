package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeRecherche;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    List<VehiculeRecherche> findByMarque(String marque);

    List<VehiculeRecherche> findByCategorie(CategorieVehicule categorie);

    List<VehiculeRecherche> findByStatut(StatutVehicule statut);

    List<VehiculeRecherche> findByMarqueContainingIgnoreCase(String marque);

    List<VehiculeRecherche> findByModeleStartingWithIgnoreCase(String modele);

    List<VehiculeRecherche> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<VehiculeRecherche> findByTarifJournalierLessThan(BigDecimal tarif);

    List<VehiculeRecherche> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    List<VehiculeRecherche> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<VehiculeRecherche> findByCategorieOrCategorie(
            CategorieVehicule premiere,
            CategorieVehicule seconde);

    List<VehiculeRecherche> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    List<VehiculeRecherche> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    List<VehiculeRecherche> findAllByOrderByTarifJournalierDesc();

    @Query("""
            select v from Vehicule v
            where v.agence.idAgence = :idAgence
            order by v.idVehicule
            """)
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
