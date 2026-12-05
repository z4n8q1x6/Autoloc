package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query("""
            select c.idClient, c.nom, c.prenom, count(r)
            from Client c left join c.reservations r
            group by c.idClient, c.nom, c.prenom
            order by c.idClient
            """)
    List<Object[]> countReservationsByClient();
}
