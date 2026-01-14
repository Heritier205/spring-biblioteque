package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Livre;
import com.heritier.biblioteque.repository.LivreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LivreService {
    private final LivreRepository livreRepository;

    LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }
//    Ajout d'un livre
    public Livre ajouterlivre(Livre livre){
        return livreRepository.save(livre);
    }
//    Modification complete d'un livre complet
    public Livre modifierLivre(long id, Livre newlivre){
        Livre livre = recupererParId(id);
        livre.setAuteur(newlivre.getAuteur());
        livre.setTitre(newlivre.getTitre());
        return livreRepository.save(livre);
    }
//    Modification partielle d'un livre
    public Livre modifierLivre(long id, Map<String, Object> updates){
        Livre livre = recupererParId(id);
        if (updates.containsKey("titre")){
            livre.setTitre((String) updates.get("titre"));
        }
        if (updates.containsKey("auteur")){
            livre.setAuteur((String) updates.get("auteur"));
        }
        return livreRepository.save(livre);
    }
//    Modifier la disponibillité livre
    Livre modifierDisponibillite(Livre livre, boolean dispo){
        livre.setDisponible(dispo);
        return livreRepository.save(livre);
    }
//    Suppression d'un livre
    public void suppressionLivre(Long id){
        Livre livre = recupererParId(id);
        if (!livre.isDisponible()){
            livreRepository.deleteById(id);
        }else{
            throw new RuntimeException("Livre en cours d'emprunt");
        }
    }
//    Lecture des livres
    public List<Livre> recupererTousLesLivres(){
        return livreRepository.findAll();
    }

    public Livre recupererParId(Long id){
        return livreRepository.findById(id).orElseThrow(() -> new RuntimeException("Livre introuvable"));
    }

    public List<Livre> recupererParAuteur(String auteur){
        return livreRepository.findByAuteur(auteur);
    }

    public Optional<Livre> recupererParTitre(String titre){
        return livreRepository.findByTitre(titre);
    }

    public List<Livre> livresDisponible(){
        return livreRepository.findByDisponibleTrue();
    }



}
