package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Utilisateur;
import com.heritier.biblioteque.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
class UtilisateurService {
    private final UtilisateurRepository utilisateurRepository;
        public UtilisateurService(UtilisateurRepository utilisateurRepository){
            this.utilisateurRepository = utilisateurRepository;
        }
//    Ajouter utilisateur
    public Utilisateur AjouterUtilisateur(Utilisateur user){
            return utilisateurRepository.save(user);
    }
//    Recuperer tous les utilisateurs
    public List<Utilisateur> RecupererTouUtilisateur(){
            return utilisateurRepository.findAll();
    }
//    Recuperation par Id
    public Utilisateur RecupererUtilisateurParId(long id){
            return utilisateurRepository.findById(id).orElseThrow(()-> new RuntimeException("Utilisateur non trouvé"));
    }
//    Supprimer Utilisateur
    void supprimerUtilisateur(long id){
            utilisateurRepository.deleteById(id);
    }

//    Modifier un utilisateur
    public Utilisateur ModifierUtilisateur(long id, Utilisateur newUtilisateur){
            Utilisateur utilisateur = RecupererUtilisateurParId(id);
            utilisateur.setNom(newUtilisateur.getNom());
            utilisateur.setEmail(newUtilisateur.getEmail());
            return utilisateurRepository.save(utilisateur);
    }
//    Modifier partiellement un  Utilisateur
    public Utilisateur ModifierUtilisateur(long id, Map<Object, String> updates){
            Utilisateur utilisateur = RecupererUtilisateurParId(id);
            if (updates.containsKey("nom")){
                utilisateur.setNom(updates.get("nom"));
            }
            if (updates.containsKey("Email")){
                utilisateur.setEmail(updates.get("Email"));
            }
            return utilisateurRepository.save(utilisateur);
    }
}
