package com.heritier.biblioteque.repository;

import com.heritier.biblioteque.entity.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    Emprunt findByDateEmprunt(LocalDate dateEmprunt);
    Emprunt findByDateRetour(LocalDate dateRetour);
    Emprunt findByLivre_Id(Long livreId);
    Emprunt findByUtilisateur_Id(Long utilisateur_id);

}
