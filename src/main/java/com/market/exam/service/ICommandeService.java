package com.market.exam.service;

import com.market.exam.dao.entities.Commande;
import com.market.exam.dao.entities.LigneCommande;
import com.market.exam.dao.entities.Produit;

import java.util.List;

public interface ICommandeService {
    Produit updateProductStcok(Long productId, int quantityChange);
    boolean passerCommande(Long clientId, List<LigneCommande> lignesCommande);
    List<Commande> getCommandesByClient(Long clientId);
}
