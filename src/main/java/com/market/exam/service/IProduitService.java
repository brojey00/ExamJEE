package com.market.exam.service;

import com.market.exam.dao.entities.Produit;

import java.util.List;
import java.util.Optional;

public interface IProduitService {
    // CRUD Operations
    List<Produit> getAllProduits();

    Optional<Produit> getProduitById(Long id);

    Produit saveProduit(Produit produit);

    Produit updateProduit(Long id, Produit produit);

    void deleteProduit(Long id);

    // Stock Management
    boolean isInStock(Long productId, int quantity);

    Produit reduceStock(Long productId, int quantity);

    Produit addStock(Long productId, int quantity);

    // Search
    List<Produit> searchByNom(String nom);
}
