package com.heritier.biblioteque.services;

import com.heritier.biblioteque.entity.Loan;
import com.heritier.biblioteque.entity.User;
import com.heritier.biblioteque.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
        public UserService(UserRepository userRepository){
            this.userRepository = userRepository;
        }
//    Ajouter utilisateur
    public void addUser(User user){
        userRepository.save(user);
    }
//    Recuperer tous les utilisateurs
    public List<User> getAllUser(){
            return userRepository.findAll();
    }
//    Recuperation par Id
    public User getUserByID(long id){
            return userRepository.findById(id).orElseThrow(()-> new RuntimeException("Utilisateur non trouvé"));
    }
//    Supprimer Utilisateur
    public void dropUser(long id){
        User user = getUserByID(id);
        if (!loanInProgress(user)){
            userRepository.deleteById(id);
        }else{
            throw new RuntimeException("L'utilisateur a un emprunt non rendu");
        }
    }

//    Modifier partiellement un  Utilisateur
    public void alterUser(long id, @NonNull Map<String, Object> updates){
            User user = getUserByID(id);
            if (updates.containsKey("name")){
                user.setName((String) updates.get("name"));
            }
            if (updates.containsKey("Email")){
                user.setEmail((String) updates.get("Email"));
            }
        userRepository.save(user);
    }
//    Emprunt en cours
    boolean loanInProgress(@NonNull User user){
            return user.getLoans().stream()
                    .anyMatch(Loan::isInProgress);
    }

}
