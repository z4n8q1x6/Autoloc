package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.AgenceRecherche;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {
    Employe getAgenceByIdAgence(Long idAgence);

    List<AgenceRecherche> findByNomEndingWithIgnoreCase(String nom);

    @Query("""
            select a.idAgence, a.nom, count(v)
            from Agence a left join a.vehicules v
            group by a.idAgence, a.nom
            order by a.idAgence
            """)
    List<Object[]> countVehiculesByAgence();
}
