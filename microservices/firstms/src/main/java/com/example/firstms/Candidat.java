package com.example.firstms;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Candidat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String prenom;
    private String adresse;

    // Constructeur vide : JPA en a besoin pour recréer un Candidat depuis la base
    public Candidat() {
    }

    // Notre constructeur : sert à créer les candidats de test dans la classe principale
    public Candidat(String nom, String prenom, String adresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
    }

    // Getters et setters : Spring les utilise pour lire et écrire les champs (et produire le JSON)
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    // toString : rend le candidat lisible quand on l'affiche dans la console
    @Override
    public String toString() {
        return "Candidat{id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", adresse=" + adresse + "}";
    }
}