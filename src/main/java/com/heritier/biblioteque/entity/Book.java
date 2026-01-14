package com.heritier.biblioteque.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Livre {
    @Id
    private Long id;

    @NotBlank // vérifie que le champ de titre n'est pas null au niveau de l'API
    @Column(nullable = false, unique = true) // equivalent de 'NOT NULL et UNIQUE' au niveau de sql dans la base
    private String titre;

    @NotBlank
    @Size(max = 255)
    @Column(nullable = false, length = 255)
    private String auteur;

    private boolean disponible = true;

    @OneToMany(mappedBy = "livre")
    private List<Emprunt> emprunts = new ArrayList<>();




    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
