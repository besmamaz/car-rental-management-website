package com.example.archi.services;

import com.example.archi.models.Commande;
import com.example.archi.repositories.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    // Récupérer toutes les commandes
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    // Changer le statut d'une commande
    public void changerStatutCommande(Long idCommande, String nouveauStatut) {
        Commande commande = commandeRepository.findById(idCommande).orElseThrow(() -> new RuntimeException("Commande non trouvée"));
        commande.setStatusCommande(nouveauStatut);
        commandeRepository.save(commande);
    }

    public Commande getCommandeById(Long commandeId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCommandeById'");
    }
}
