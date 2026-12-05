package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.NombreReservationsParClient;

import java.util.List;

public interface IClientService {

    Client ajouterClient(Client client);
    Client modifierClient(Client client);
    Client afficherClientById(Long id);
    List<Client> afficherAllClients();
    void supprimerClient(Long id);

    List<NombreReservationsParClient> countReservationsByClient();
}
