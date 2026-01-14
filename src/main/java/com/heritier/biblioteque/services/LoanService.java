package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Emprunt;
import com.heritier.biblioteque.entity.Livre;
import com.heritier.biblioteque.entity.Utilisateur;
import com.heritier.biblioteque.repository.EmpruntRepository;
import com.heritier.biblioteque.repository.LivreRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
class EmpruntService {
    private final EmpruntRepository empruntRepository ;
    private final LivreRepository livreRepository;
    private final LivreService livreService;
    private final UtilisateurService utilisateurService;

    EmpruntService(EmpruntRepository empruntRepository, LivreRepository livreRepository, LivreService livreService, UtilisateurService utilisateurService) {
        this.empruntRepository = empruntRepository;
        this.livreRepository = livreRepository;
        this.livreService = livreService;
        this.utilisateurService = utilisateurService;
    }

//    Ajout d'un emprunt
    Emprunt ajoutEmprunt(Emprunt emprunt){
        Livre livre = livreService.recupererParId(emprunt.getLivre().getId());
        Utilisateur utilisateur = utilisateurService.recupererUtilisateurParId(emprunt.getUtilisateur().getId());

        if (livre.isDisponible()){
            livreService.modifierDisponibillite(livre, false);
            emprunt.setDateEmprunt(LocalDate.now());
            return empruntRepository.save(emprunt);
        }else{
            throw new RuntimeException("Le livre mentioné est déja en couors d'emprunt");
        }
    }
//    Retour emprunt (modification)
    Emprunt retourEmprunt(long id){
        Emprunt emprunt = recupererEmpruntParId(id);
        Livre livre = livreService.recupererParId(emprunt.getLivre().getId());

        if (!emprunt.isEnCours()){
            throw new RuntimeException("cet emprunt a deja été retourné");
        }
        emprunt.setDateRetour(LocalDate.now());
        emprunt.setEnCours(false);
        livreService.modifierDisponibillite(livre, true);
        return empruntRepository.save(emprunt);
    }


//    Recuperer tous les emprunts
    List<Emprunt> recupererToutEmprunt(){
        return empruntRepository.findAll();
    }
//    Recuperer un emprunt par id
    Emprunt recupererEmpruntParId(long id){
        return empruntRepository.findById(id).orElseThrow(() -> new RuntimeException("Emprunt inexistant "));
    }

}
