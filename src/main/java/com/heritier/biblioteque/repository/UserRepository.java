package com.heritier.biblioteque.repository;

import com.heritier.biblioteque.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByName(String nom);
    User findByEmail(String email);
}
