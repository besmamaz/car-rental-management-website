package com.example.archi.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "commandes")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_commande")
    private Long idCommande; // id_commande

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // Lien vers le client*
  

    @ManyToOne
    @JoinColumn(name = "voiture_id", nullable = false)
    private Voiture voiture; // Lien vers la voiture concernée

    @Column(nullable = false)
    private Double prixTotal = 0.0; // prix_total

    @Column(nullable = false, length = 50)
    private String statusCommande; // status_commande

    @Column(nullable = false)
    private LocalDateTime dateCommande; // date_commande

    @Column(nullable = false)
    private Double acompte; // Acompte, calculé comme 10% du prix_total

    @OneToOne(mappedBy = "commande", cascade = CascadeType.ALL)
    private DetailsCommande detailsCommande; // Relation avec la classe DetailsCommande

    @OneToOne(mappedBy = "commande", cascade = CascadeType.ALL)
    private Paiement paiement; // Relation avec la classe Paiement

    // Constructeur par défaut
    public Commande() {
        this.dateCommande = LocalDateTime.now();
        this.statusCommande = "EN_ATTENTE";
        this.acompte = 0.1 * this.prixTotal; // Acompte = 10% du prix total
    }

    // Constructeur avec paramètres
    public Commande(User user, Voiture voiture, Double prixTotal, String statusCommande, DetailsCommande detailsCommande) {
        this.user = user;
        this.voiture = voiture;
        this.prixTotal = prixTotal;
        this.statusCommande = statusCommande;
        this.dateCommande = LocalDateTime.now();
        this.acompte = prixTotal * 0.1; // Calcul de l'acompte
        this.detailsCommande = detailsCommande;
    }

    // Getters et setters
    public Long getIdCommande() {
        return idCommande;
    }

    public void setIdCommande(Long idCommande) {
        this.idCommande = idCommande;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public void setVoiture(Voiture voiture) {
        this.voiture = voiture;
    }

    public Double getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(Double prixTotal) {
        this.prixTotal = prixTotal;
        this.acompte = prixTotal * 0.1; // Met à jour l'acompte en fonction du prix total
    }

    public String getStatusCommande() {
        return statusCommande;
    }

    public void setStatusCommande(String statusCommande) {
        this.statusCommande = statusCommande;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public Double getAcompte() {
        return acompte;
    }

    public void setAcompte(Double acompte) {
        this.acompte = acompte;
    }

    public DetailsCommande getDetailsCommande() {
        return detailsCommande;
    }

    public void setDetailsCommande(DetailsCommande detailsCommande) {
        this.detailsCommande = detailsCommande;
    }

    public Paiement getPaiement() {
        return paiement;
    }

    public void setPaiement(Paiement paiement) {
        this.paiement = paiement;
    }
}
