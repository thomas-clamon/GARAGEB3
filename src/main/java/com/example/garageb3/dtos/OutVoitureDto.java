package com.example.garageb3.dtos;

public class OutVoitureDto {

    private String plaque;
    private String Description; // Marque, couleur, killometrage, prix;

    private String age;

    public String getPlaque() {
        return plaque;
    }

    public void setPlaque(String plaque) {
        this.plaque = plaque;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }
}
