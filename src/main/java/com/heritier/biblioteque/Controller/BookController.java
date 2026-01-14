package com.heritier.biblioteque.Controller;

import com.heritier.biblioteque.entity.Livre;
import com.heritier.biblioteque.services.LivreService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livre")
class LivreController {
    private final LivreService livreService;

    LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    List<Livre> getAllLivre(){
        return livreService.recupererTousLesLivres();
    }

    @GetMapping("/{id}")
    Livre getLivreById(@PathVariable long id){
        return livreService.recupererParId(id);
    }

    @PostMapping
    AjouterLivre(@RequestBody Livre livre){
        livreService.ajouterlivre(livre);
    }
}
