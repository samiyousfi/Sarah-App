package com.example.Sarah.BB.app.repository;

import com.example.Sarah.BB.app.Model.Adherent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Iadherent extends JpaRepository<Adherent,Integer> {
    boolean existsByMatt(String matt);
}
