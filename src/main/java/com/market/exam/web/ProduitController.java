package com.market.exam.web;

import com.market.exam.dao.entities.Produit;
import com.market.exam.service.IProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private IProduitService produitService;

    // List all products
    @GetMapping("")
    public String listProduits(Model model) {
        List<Produit> produits = produitService.getAllProduits();
        model.addAttribute("produits", produits);
        return "produits/liste";
    }

    // Show product details
    @GetMapping("/{id}")
    public String showProduit(@PathVariable("id") Long id, Model model) {
        Optional<Produit> produit = produitService.getProduitById(id);
        if (produit.isPresent()) {
            model.addAttribute("produit", produit.get());
            return "produits/detail";
        }
        return "redirect:/produits";
    }

    // Show form to create new product
    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("produit", new Produit());
        return "produits/formulaire";
    }

    // Handle product creation
    @PostMapping("/nouveau")
    public String createProduit(@ModelAttribute Produit produit, RedirectAttributes redirectAttributes) {
        produitService.saveProduit(produit);
        redirectAttributes.addFlashAttribute("successMessage", "Produit créé avec succès!");
        return "redirect:/produits";
    }

    // Show form to edit product
    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Optional<Produit> produit = produitService.getProduitById(id);
        if (produit.isPresent()) {
            model.addAttribute("produit", produit.get());
            model.addAttribute("isEdit", true);
            return "produits/formulaire";
        }
        return "redirect:/produits";
    }

    // Handle product update
    @PostMapping("/{id}/modifier")
    public String updateProduit(@PathVariable("id") Long id, @ModelAttribute Produit produit,
            RedirectAttributes redirectAttributes) {
        produitService.updateProduit(id, produit);
        redirectAttributes.addFlashAttribute("successMessage", "Produit mis à jour avec succès!");
        return "redirect:/produits/" + id;
    }

    // Delete product
    @PostMapping("/{id}/supprimer")
    public String deleteProduit(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        produitService.deleteProduit(id);
        redirectAttributes.addFlashAttribute("successMessage", "Produit supprimé avec succès!");
        return "redirect:/produits";
    }

    // Search products
    @GetMapping("/recherche")
    public String searchProduits(@RequestParam("nom") String nom, Model model) {
        List<Produit> produits = produitService.searchByNom(nom);
        model.addAttribute("produits", produits);
        model.addAttribute("searchTerm", nom);
        return "produits/liste";
    }

    // Update stock
    @PostMapping("/{id}/stock")
    public String updateStock(@PathVariable("id") Long id,
            @RequestParam("action") String action,
            @RequestParam("quantite") int quantite,
            RedirectAttributes redirectAttributes) {
        Produit produit;
        if ("add".equals(action)) {
            produit = produitService.addStock(id, quantite);
        } else {
            produit = produitService.reduceStock(id, quantite);
        }

        if (produit != null) {
            redirectAttributes.addFlashAttribute("successMessage", "Stock mis à jour avec succès!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Erreur lors de la mise à jour du stock.");
        }
        return "redirect:/produits/" + id;
    }
}
