package com.example.garageb3.dtos;

import java.time.LocalDate;

public class InVoitureDto {

    private String marque;
    private String couleur;
    private String plaque;

    private Float prix;

    private Integer killometrage;

    private LocalDate date_circulation;

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getPlaque() {
        return plaque;
    }

    public void setPlaque(String plaque) {
        this.plaque = plaque;
    }

    public Float getPrix() {
        return prix;
    }

    public void setPrix(Float prix) {
        this.prix = prix;
    }

    public Integer getKillometrage() {
        return killometrage;
    }

    public void setKillometrage(Integer killometrage) {
        this.killometrage = killometrage;
    }

    public LocalDate getDate_circulation() {
        return date_circulation;
    }

    public void setDate_circulation(LocalDate date_circulation) {
        this.date_circulation = date_circulation;
    }
}