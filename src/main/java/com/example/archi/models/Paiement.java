package com.example.archi.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "paiement")
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement; // Identifiant unique du paiement

    @Column(name = "num_carte_bancaire", nullable = false, length = 16)
    private String numCarteBancaire; // Numéro de carte bancaire

    @Column(nullable = false, length = 3)
    private String cvv; // Code CVV

    @Column(name = "date_expiration_carte", nullable = false)
    private LocalDate dateExpirationCarte; // Date d'expiration de la carte

    @OneToOne
    @JoinColumn(name = "commande_id", nullable = false, unique = true)
    private Commande commande; // Relation avec la table commandes

    // Constructeur par défaut
    public Paiement() {
    }

    // Constructeur avec paramètres
    public Paiement(String numCarteBancaire, String cvv, LocalDate dateExpirationCarte, Commande commande) {
        this.numCarteBancaire = numCarteBancaire;
        this.cvv = cvv;
        this.dateExpirationCarte = dateExpirationCarte;
        this.commande = commande;
    }

    // Getters et setters
    public Long getIdPaiement() {
        return idPaiement;
    }

    public void setIdPaiement(Long idPaiement) {
        this.idPaiement = idPaiement;
    }

    public String getNumCarteBancaire() {
        return numCarteBancaire;
    }

    public void setNumCarteBancaire(String numCarteBancaire) {
        this.numCarteBancaire = numCarteBancaire;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public LocalDate getDateExpirationCarte() {
        return dateExpirationCarte;
    }

    public void setDateExpirationCarte(LocalDate dateExpirationCarte) {
        this.dateExpirationCarte = dateExpirationCarte;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }
}
