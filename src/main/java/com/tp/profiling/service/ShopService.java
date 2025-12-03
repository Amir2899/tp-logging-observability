package com.tp.profiling.service;

import com.tp.profiling.model.Product;
import com.tp.profiling.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// Imports pour écrire du JSON structuré facilement
import static net.logstash.logback.argument.StructuredArguments.value;

@Service
public class ShopService {

    // Déclaration du Logger
    private static final Logger logger = LoggerFactory.getLogger(ShopService.class);

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        // Log pour le profil "Lecture" [cite: 25]
        logger.info("Récupération de tous les produits",
                value("action_type", "READ"),
                value("target", "ALL_PRODUCTS"));

        return productRepository.findAll();
    }

    public Product getProductById(int id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erreur: Produit ID " + id + " introuvable."));

        // Log pour le profil "Recherche" (et prix pour détecter les produits chers) [cite: 27]
        logger.info("Recherche produit",
                value("action_type", "SEARCH"),
                value("product_id", id),
                value("product_price", p.getPrice()));

        return p;
    }

    public Product addProduct(Product p) {
        if (productRepository.existsById(p.getId())) {
            logger.warn("Tentative d'ajout échouée", value("product_id", p.getId()));
            throw new RuntimeException("Erreur: Un produit avec l'ID " + p.getId() + " existe déjà.");
        }
        Product saved = productRepository.save(p);

        // Log pour le profil "Écriture" [cite: 26]
        logger.info("Produit ajouté",
                value("action_type", "WRITE"),
                value("operation", "CREATE"),
                value("product_id", p.getId()));
        return saved;
    }

    public void deleteProduct(int id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Erreur: Impossible de supprimer. Produit ID " + id + " introuvable.");
        }
        productRepository.deleteById(id);

        // Log pour le profil "Écriture" [cite: 26]
        logger.info("Produit supprimé",
                value("action_type", "WRITE"),
                value("operation", "DELETE"),
                value("product_id", id));
    }

    public Product updateProduct(Product p) {
        if (!productRepository.existsById(p.getId())) {
            throw new RuntimeException("Erreur: Impossible de mettre à jour. Produit ID " + p.getId() + " introuvable.");
        }
        Product saved = productRepository.save(p);

        // Log pour le profil "Écriture" [cite: 26]
        logger.info("Produit mis à jour",
                value("action_type", "WRITE"),
                value("operation", "UPDATE"),
                value("product_id", p.getId()));
        return saved;
    }
}