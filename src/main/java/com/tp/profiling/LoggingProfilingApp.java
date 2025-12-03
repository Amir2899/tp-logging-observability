package com.tp.profiling;

import com.tp.profiling.model.Product;
import com.tp.profiling.service.ShopService;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Date;
import java.util.Scanner;

@SpringBootApplication
public class LoggingProfilingApp implements CommandLineRunner {

    @Autowired
    private ShopService shopService;

    public static void main(String[] args) {
        SpringApplication.run(LoggingProfilingApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- APPLICATION DÉMARRÉE ---");

        boolean appRunning = true;

        // BOUCLE PRINCIPALE (L'application reste ouverte)
        while (appRunning) {
            System.out.println("\n=================================");
            System.out.println("NOUVELLE SESSION");
            System.out.print("Entrez votre ID Utilisateur (ou tapez 'exit' pour fermer l'app) : ");
            String input = scanner.nextLine();

            // Vérification pour fermer l'application complètement
            if ("exit".equalsIgnoreCase(input)) {
                appRunning = false;
                System.out.println("Fermeture de l'application...");
                //System.exit(0); // Arrêt propre
                break;
            }

            // On configure le contexte pour cet utilisateur
            String userId = input;
            MDC.put("userId", userId);

            boolean sessionRunning = true;

            // BOUCLE DE SESSION (L'utilisateur est connecté)
            while (sessionRunning) {
                System.out.println("\n--- MENU CLI (User: " + userId + ") ---");
                System.out.println("1. Afficher produits (Log: READ)");
                System.out.println("2. Chercher par ID (Log: SEARCH)");
                System.out.println("3. Ajouter produit (Log: WRITE)");
                System.out.println("4. Supprimer produit (Log: WRITE)");
                System.out.println("5. Modifier produit (Log: WRITE)");
                System.out.println("0. SE DÉCONNECTER"); // Changement du libellé
                System.out.print("Votre choix: ");

                try {
                    int choice = Integer.parseInt(scanner.nextLine()); // Utilisation de parse pour éviter les bugs de buffer

                    switch (choice) {
                        case 1:
                            shopService.getAllProducts().forEach(System.out::println);
                            break;
                        case 2:
                            System.out.print("ID: ");
                            // Petit hack pour lire un int proprement
                            int searchId = Integer.parseInt(scanner.nextLine());
                            System.out.println(shopService.getProductById(searchId));
                            break;
                        case 3:
                            System.out.print("ID: "); int nid = Integer.parseInt(scanner.nextLine());
                            System.out.print("Nom: "); String nname = scanner.nextLine();
                            System.out.print("Prix: "); double nprice = Double.parseDouble(scanner.nextLine());
                            System.out.print("Date (YYYY-MM-DD): ");
                            shopService.addProduct(new Product(nid, nname, nprice, Date.valueOf(scanner.nextLine())));
                            System.out.println("Succès.");
                            break;
                        case 4:
                            System.out.print("ID: ");
                            shopService.deleteProduct(Integer.parseInt(scanner.nextLine()));
                            System.out.println("Supprimé.");
                            break;
                        case 5:
                            System.out.print("ID: "); int uid = Integer.parseInt(scanner.nextLine());
                            System.out.print("Nom: "); String uname = scanner.nextLine();
                            System.out.print("Prix: "); double uprice = Double.parseDouble(scanner.nextLine());
                            System.out.print("Date: ");
                            shopService.updateProduct(new Product(uid, uname, uprice, Date.valueOf(scanner.nextLine())));
                            System.out.println("Mis à jour.");
                            break;
                        case 0:
                            // ON QUITTE LA SESSION, MAIS PAS L'APP
                            sessionRunning = false;
                            System.out.println("Déconnexion en cours...");
                            break;
                        default:
                            System.out.println("Choix invalide.");
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Erreur : Veuillez entrer un nombre valide.");
                } catch (Exception e) {
                    System.err.println("ERREUR MÉTIER : " + e.getMessage());
                }
            }

            // Une fois la session finie, on nettoie le MDC pour le prochain utilisateur
            MDC.clear();
        }
    }
}