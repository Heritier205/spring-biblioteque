package com.heritier.biblioteque.services;

import com.heritier.biblioteque.repository.EmpruntRepository;
import org.springframework.stereotype.Service;

@Service
class EmpruntService {
    private final EmpruntRepository empruntRepository ;

    EmpruntService(EmpruntRepository empruntRepository) {
        this.empruntRepository = empruntRepository;
    }

//    Utilisateur

}
