package com.example.archi.services;

import com.example.archi.models.Commande;
import com.example.archi.models.DetailsCommande;
import com.example.archi.models.Paiement;
import com.example.archi.models.Voiture;
import com.example.archi.repositories.CommandeRepository;
import com.example.archi.repositories.VoitureRepository;
import com.example.archi.repositories.DetailsCommandeRepository; // Add this import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FormCommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private DetailsCommandeRepository detailsCommandeRepository;

    public void saveCommande(Commande commande, DetailsCommande detailsCommande, Paiement paiement) {
        // Relations entre les entités
        detailsCommande.setCommande(commande);
        paiement.setCommande(commande);

        commande.setDetailsCommande(detailsCommande);
        commande.setPaiement(paiement);

        // Sauvegarde
        commandeRepository.save(commande);
    }

    public Voiture findVoitureById(Long voitureId) {
        return voitureRepository.findById(voitureId).orElse(null);

    }
    public Commande findCommandeById(Long commandeId) {
        return commandeRepository.findById(commandeId).orElse(null);
    }
}
