package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Emprunt;
import com.heritier.biblioteque.entity.Utilisateur;
import com.heritier.biblioteque.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UtilisateurService {
    private final UtilisateurRepository utilisateurRepository;
        public UtilisateurService(UtilisateurRepository utilisateurRepository){
            this.utilisateurRepository = utilisateurRepository;
        }
//    Ajouter utilisateur
    public Utilisateur ajouterUtilisateur(Utilisateur user){
            return utilisateurRepository.save(user);
    }
//    Recuperer tous les utilisateurs
    public List<Utilisateur> recupererTouUtilisateur(){
            return utilisateurRepository.findAll();
    }
//    Recuperation par Id
    public Utilisateur recupererUtilisateurParId(long id){
            return utilisateurRepository.findById(id).orElseThrow(()-> new RuntimeException("Utilisateur non trouvé"));
    }
//    Supprimer Utilisateur
    void supprimerUtilisateur(long id){
        Utilisateur utilisateur = recupererUtilisateurParId(id);
        if (!empruntEnCours(utilisateur)){
            utilisateurRepository.deleteById(id);
        }else{
            throw new RuntimeException("L'utilisateur a un emprunt non rendu");
        }
    }

//    Modifier partiellement un  Utilisateur
    public Utilisateur modifierUtilisateur(long id, Map<String, Object> updates){
            Utilisateur utilisateur = recupererUtilisateurParId(id);
            if (updates.containsKey("nom")){
                utilisateur.setNom(updates.get("nom"));
            }
            if (updates.containsKey("Email")){
                utilisateur.setEmail(updates.get("Email"));
            }
            return utilisateurRepository.save(utilisateur);
    }
//    Emprunt en cours
    boolean empruntEnCours(Utilisateur utilisateur){
            return utilisateur.getEmprunts().stream()
                    .anyMatch(Emprunt::isEnCours);
    }

}
