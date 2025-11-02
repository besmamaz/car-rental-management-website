package com.example.archi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "details_commande")
public class DetailsCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetailsCommande;

    @NotBlank
    private String wilaya;

    @NotBlank
    private String commune;

    @NotBlank
    @Pattern(regexp = "\\+?\\d{10,15}", message = "Invalid phone number format")
    private String tel;

    @NotNull
    @FutureOrPresent
    private LocalDateTime dateLivraison;

    @OneToOne
    @JoinColumn(name = "commande_id", nullable = false)
    private Commande commande; // Link to the Commande entity

    
    // Constructeur par défaut
    public DetailsCommande() {
    }

    // Constructeur avec paramètres
    public DetailsCommande(String wilaya, String commune, String tel, LocalDateTime dateLivraison, Commande commande) {
        this.wilaya = wilaya;
        this.commune = commune;
        this.tel = tel;
        this.dateLivraison = dateLivraison;
        this.commande = commande;
    }

    // Getters et setters
    public Long getIdDetailsCommande() {
        return idDetailsCommande;
    }

    public void setIdDetailsCommande(Long idDetailsCommande) {
        this.idDetailsCommande = idDetailsCommande;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public String getWilaya() {
        return wilaya;
    }

    public void setWilaya(String wilaya) {
        this.wilaya = wilaya;
    }

    public String getCommune() {
        return commune;
    }

    public void setCommune(String commune) {
        this.commune = commune;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public LocalDateTime getDateLivraison() {
        return dateLivraison;
    }

    public void setDateLivraison(LocalDateTime dateLivraison) {
        this.dateLivraison = dateLivraison;
    }
}
