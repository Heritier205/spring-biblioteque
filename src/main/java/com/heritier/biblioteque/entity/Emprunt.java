package com.heritier.biblioteque.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
public class Emprunt {
    @Id
    private Long id;

    @Column(nullable = false)
    private LocalDate dateEmprunt = LocalDate.now();

    @Column
    private LocalDate dateRetour = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "livre_id", nullable = false)
    private Livre livre;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id" , nullable = false)
    private Utilisateur utilisateur;




    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
