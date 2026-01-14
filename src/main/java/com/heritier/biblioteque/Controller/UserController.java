package com.heritier.biblioteque.Controller;

import com.heritier.biblioteque.entity.Utilisateur;
import com.heritier.biblioteque.services.UtilisateurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UtilisateurController {
    private final UtilisateurService utilisateurService;

    UtilisateurController(UtilisateurService utilisateurService){
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    List<Utilisateur> getAllUsers(){
        return utilisateurService.recupererTouUtilisateur();
    }

    @GetMapping("/{id}")
    Utilisateur getUser(@PathVariable long id){
        return utilisateurService.recupererUtilisateurParId(id);
    }

    @PostMapping
    void createUser(@RequestBody Utilisateur user){
        utilisateurService.ajouterUtilisateur(user);
    }

    @PatchMapping("/{id}")
    void alterUser(
            @PathVariable long id,
            @RequestBody Map<String, Object> updates){
        utilisateurService.modifierUtilisateur(id, updates);
    }

}
