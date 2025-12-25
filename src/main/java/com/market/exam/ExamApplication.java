package com.market.exam;

import com.market.exam.dao.entities.Client;
import com.market.exam.dao.entities.Commande;
import com.market.exam.dao.entities.LigneCommande;
import com.market.exam.dao.entities.Produit;
import com.market.exam.dao.repositories.ClientRepository;
import com.market.exam.dao.repositories.CommandeRepository;
import com.market.exam.dao.repositories.LigneCommandeRepository;
import com.market.exam.dao.repositories.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ExamApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExamApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ClientRepository clientRepository,
            ProduitRepository produitRepository,
            CommandeRepository commandeRepository,
            LigneCommandeRepository ligneCommandeRepository) {
        return args -> {

            Produit p1 = new Produit(null, "Laptop HP", "Ordinateur portable 15 pouces", 8500.0, 50);
            Produit p2 = new Produit(null, "Smartphone Samsung", "Galaxy S24 128GB", 4200.0, 100);
            Produit p3 = new Produit(null, "Tablette iPad", "iPad Air 64GB", 6800.0, 30);
            Produit p4 = new Produit(null, "Casque Sony", "Casque Bluetooth", 1500.0, 75);
            Produit p5 = new Produit(null, "Clavier Logitech", "Clavier mécanique RGB", 950.0, 60);
            produitRepository.save(p1);
            produitRepository.save(p2);
            produitRepository.save(p3);
            produitRepository.save(p4);
            produitRepository.save(p5);

            Client c1 = new Client(null, "Ahmed Benali", "ahmed@email.com", "Casablanca", null);
            Client c2 = new Client(null, "Fatima Zahra", "fatima@email.com", "Rabat", null);
            Client c3 = new Client(null, "Karim Alaoui", "karim@email.com", "Marrakech", null);
            clientRepository.save(c1);
            clientRepository.save(c2);
            clientRepository.save(c3);

            Commande cmd1 = new Commande(null, c1, null);
            commandeRepository.save(cmd1);
            LigneCommande lc1 = new LigneCommande(null, cmd1, p1, 1);
            LigneCommande lc2 = new LigneCommande(null, cmd1, p4, 2);
            ligneCommandeRepository.save(lc1);
            ligneCommandeRepository.save(lc2);

            Commande cmd2 = new Commande(null, c1, null);
            commandeRepository.save(cmd2);
            LigneCommande lc3 = new LigneCommande(null, cmd2, p5, 1);
            ligneCommandeRepository.save(lc3);

            Commande cmd3 = new Commande(null, c2, null);
            commandeRepository.save(cmd3);
            LigneCommande lc4 = new LigneCommande(null, cmd3, p2, 2);
            LigneCommande lc5 = new LigneCommande(null, cmd3, p3, 1);
            ligneCommandeRepository.save(lc4);
            ligneCommandeRepository.save(lc5);

            Commande cmd4 = new Commande(null, c3, null);
            commandeRepository.save(cmd4);
            LigneCommande lc6 = new LigneCommande(null, cmd4, p1, 2);
            LigneCommande lc7 = new LigneCommande(null, cmd4, p2, 1);
            ligneCommandeRepository.save(lc6);
            ligneCommandeRepository.save(lc7);

        };
    }
}
