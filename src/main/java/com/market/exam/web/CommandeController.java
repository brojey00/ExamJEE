package com.market.exam.web;

import com.market.exam.dao.entities.Commande;
import org.springframework.ui.Model;
import com.market.exam.dao.entities.LigneCommande;
import com.market.exam.dao.entities.Produit;

import com.market.exam.dao.repositories.ProduitRepository;
import com.market.exam.service.CommandeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("")
public class CommandeController {
    @Autowired
    private CommandeServiceImpl commandeservice;
    @Autowired
    private ProduitRepository produitRepository;
    @PostMapping("/commande/nouvelle")
    public String passercommande(@RequestParam("clientId") Long clientId, @RequestParam("productIds") List<Long> productIds ,@RequestParam("quantities") List<Integer> quantities){
        List<LigneCommande> lignes = new ArrayList<>();
        for (int i = 0; i < productIds.size(); i++) {
            Produit produit = produitRepository.findById(productIds.get(i))
                    .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
            LigneCommande ligne = new LigneCommande();
            ligne.setProduit(produit);
            ligne.setQuantite(quantities.get(i));
            lignes.add(ligne);
        }
        commandeservice.passerCommande(clientId, lignes);
        return "commandepasse";
    }
    @GetMapping("/{clientId}/commandes")
    public String historique(@PathVariable("clientId") Long clientId, Model model){
        List<Commande> commandes = commandeservice.getCommandesByClient( clientId );
        model.addAttribute("commandes",commandes);
        return "historiqueCommandesClient";
    }
}
