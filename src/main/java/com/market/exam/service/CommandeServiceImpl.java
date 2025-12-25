package com.market.exam.service;

import com.market.exam.dao.entities.Client;
import com.market.exam.dao.entities.Commande;
import com.market.exam.dao.entities.LigneCommande;
import com.market.exam.dao.entities.Produit;
import com.market.exam.dao.repositories.ClientRepository;
import com.market.exam.dao.repositories.CommandeRepository;
import com.market.exam.dao.repositories.LigneCommandeRepository;
import com.market.exam.dao.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeServiceImpl implements ICommandeService {
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private LigneCommandeRepository ligneCommandeRepository;

    private boolean verifyProduct(Long Id) {
        if (produitRepository.findById(Id).isPresent()) {
            return true;
        }
        return false;
    }

    @Override
    public Produit updateProductStcok(Long productId, int quantityChange) {
        if (verifyProduct(productId)) {
            Produit produit = produitRepository.findById(productId).get();
            if (quantityChange >= 0) {
                produit.setQuantite(quantityChange);
                return produitRepository.save(produit);
            }
        }
        return null;
    }

    @Override
    public boolean passerCommande(Long clientId, List<LigneCommande> lignesCommande) {
        Commande commande = new Commande();
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
        commande.setClient(client);
        commandeRepository.save(commande);
        for (LigneCommande ligneCommande : lignesCommande) {
            ligneCommande.setCommande(commande);
            ligneCommandeRepository.save(ligneCommande);
        }
        return true;
    }

    @Override
    public List<Commande> getCommandesByClient(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
        return client.getCommandes();
    }
}
