package com.market.exam.dao.repositories;

import com.market.exam.dao.entities.Commande;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande,Long> {
}
