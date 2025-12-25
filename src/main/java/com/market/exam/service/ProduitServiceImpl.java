package com.market.exam.service;

import com.market.exam.dao.entities.Produit;
import com.market.exam.dao.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProduitServiceImpl implements IProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }

    @Override
    public Produit saveProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public Produit updateProduit(Long id, Produit produit) {
        Optional<Produit> existingProduit = produitRepository.findById(id);
        if (existingProduit.isPresent()) {
            Produit p = existingProduit.get();
            p.setNom(produit.getNom());
            p.setDescription(produit.getDescription());
            p.setPrix(produit.getPrix());
            p.setQuantite(produit.getQuantite());
            return produitRepository.save(p);
        }
        return null;
    }

    @Override
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public boolean isInStock(Long productId, int quantity) {
        Optional<Produit> produit = produitRepository.findById(productId);
        return produit.map(p -> p.getQuantite() >= quantity).orElse(false);
    }

    @Override
    public Produit reduceStock(Long productId, int quantity) {
        Optional<Produit> optionalProduit = produitRepository.findById(productId);
        if (optionalProduit.isPresent()) {
            Produit produit = optionalProduit.get();
            if (produit.getQuantite() >= quantity) {
                produit.setQuantite(produit.getQuantite() - quantity);
                return produitRepository.save(produit);
            }
        }
        return null;
    }

    @Override
    public Produit addStock(Long productId, int quantity) {
        Optional<Produit> optionalProduit = produitRepository.findById(productId);
        if (optionalProduit.isPresent()) {
            Produit produit = optionalProduit.get();
            produit.setQuantite(produit.getQuantite() + quantity);
            return produitRepository.save(produit);
        }
        return null;
    }

    @Override
    public List<Produit> searchByNom(String nom) {
        return produitRepository.findAll().stream()
                .filter(p -> p.getNom().toLowerCase().contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }
}
