package com.example.garageb3.entities;

import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Entity
@Table(name ="Voitures")
public class VoitureEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer ID;

    @Column(name = "marque")
    private String marque;

    @Column(name = "couleur")
    private String color;

    @Column(name = "prix")
    private Float prix;

    @Column(name = "plaque")
    private String plaque;

    @Column(name = "killometrage")
    private Integer kilometrage;

    @Column(name = "date_mise_circulation")
    private LocalDate date_service;

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Float getPrix() {
        return prix;
    }

    public void setPrix(Float prix) {
        this.prix = prix;
    }

    public String getPlaque() {
        return plaque;
    }

    public void setPlaque(String plaque) {
        this.plaque = plaque;
    }

    public Integer getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(Integer kilometrage) {
        this.kilometrage = kilometrage;
    }

    public LocalDate getDate_service() {
        return date_service;
    }

    public void setDate_service(LocalDate date_service) {
        this.date_service = date_service;
    }

}
