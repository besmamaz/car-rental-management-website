package com.example.archi.models;

import java.time.LocalTime;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "seance_test")
public class SeanceTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_test")
    private Long idTest;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_test", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Ajout de l'annotation pour spécifier le format attendu
    private Date dateTest;

    @Column(name = "status_test", nullable = false)
    private String statusTest;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private User client;

    @ManyToOne
    @JoinColumn(name = "id_voiture", nullable = false)
    private Voiture voiture;

    @Column(name = "time_test") // Colonne pour l'heure du test
    private LocalTime timeTest;

    public SeanceTest() {
        this.statusTest = "pending";  
    }

    @PrePersist
    public void setDefaultStatus() {
        if (this.statusTest == null) {
            this.statusTest = "pending"; // Assurez-vous que le statut est "pending" si non défini
        }
    }

    // Getters et setters
    public Long getIdTest() {
        return idTest;
    }

    public void setIdTest(Long idTest) {
        this.idTest = idTest;
    }

    public Date getDateTest() {
        return dateTest;
    }

    public void setDateTest(Date dateTest) {
        this.dateTest = dateTest;
    }

    public String getStatusTest() {
        return statusTest;
    }

    public void setStatusTest(String statusTest) {
        this.statusTest = statusTest;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public void setVoiture(Voiture voiture) {
        this.voiture = voiture;
    }

    public LocalTime getTimeTest() {
        return timeTest;
    }

    public void setTimeTest(LocalTime timeTest) {
        this.timeTest = timeTest;
    }
}
