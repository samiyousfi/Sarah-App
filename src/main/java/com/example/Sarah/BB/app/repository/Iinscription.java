package com.example.Sarah.BB.app.repository;

import com.example.Sarah.BB.app.Model.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface Iinscription extends JpaRepository<Inscription,Integer> {
    List<Inscription> findByStatut(String statut);
    boolean existsByMatt(String matt);
}
