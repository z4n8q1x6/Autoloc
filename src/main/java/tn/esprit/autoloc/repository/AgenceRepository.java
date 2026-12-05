package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.AgenceRecherche;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {
    Employe getAgenceByIdAgence(Long idAgence);

    List<AgenceRecherche> findByNomEndingWithIgnoreCase(String nom);
}
