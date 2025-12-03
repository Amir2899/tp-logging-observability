package com.tp.profiling;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class ProfileAnalyzer {

    public static void main(String[] args) {
        // Le fichier généré par votre execution précédente
        File logFile = new File("logs/profiling.json");
        ObjectMapper mapper = new ObjectMapper();

        Map<String, UserStats> userStatsMap = new HashMap<>();

        System.out.println("--- ANALYSE DES PROFILS UTILISATEURS ---");

        try (BufferedReader br = new BufferedReader(new FileReader(logFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    JsonNode node = mapper.readTree(line);

                    if (node.has("userId") && node.has("action_type")) {
                        String userId = node.get("userId").asText();
                        String actionType = node.get("action_type").asText();

                        UserStats stats = userStatsMap.getOrDefault(userId, new UserStats(userId));

                        // Compteurs basés sur les logs
                        if ("READ".equals(actionType)) {
                            stats.readCount++;
                        } else if ("WRITE".equals(actionType)) {
                            stats.writeCount++;
                        } else if ("SEARCH".equals(actionType)) {
                            stats.searchCount++;
                            // Détection produits chers (> 100€)
                            if (node.has("product_price") && node.get("product_price").asDouble() > 100.0) {
                                stats.expensiveSearchCount++;
                            }
                        }
                        userStatsMap.put(userId, stats);
                    }
                } catch (Exception e) {
                    // Ignorer erreurs de parsing
                }
            }

            // Affichage
            for (UserStats stats : userStatsMap.values()) {
                System.out.println(stats);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static class UserStats {
        String userId;
        int readCount = 0;
        int writeCount = 0;
        int searchCount = 0;
        int expensiveSearchCount = 0;

        public UserStats(String userId) { this.userId = userId; }

        // Logique métier pour attribuer les profils (Question 3 a,b,c)
        public String determineProfile() {
            // [cite: 26] Profil Écriture (Mostly write)
            if (writeCount > readCount && writeCount > searchCount) {
                return "ADMINISTRATEUR (Profil Écriture)";
            }
            // [cite: 27] Profil Expensive Search
            else if (searchCount > 0 && expensiveSearchCount >= (searchCount / 2.0)) {
                return "ACHETEUR LUXE (Cherche produits chers)";
            }
            // [cite: 25] Profil Lecture (Mostly read) par défaut
            else {
                return "VISITEUR (Profil Lecture)";
            }
        }

        @Override
        public String toString() {
            return String.format("User %s : [Read: %d, Write: %d, Search: %d (Dont chers: %d)] -> PROFIL : %s",
                    userId, readCount, writeCount, searchCount, expensiveSearchCount, determineProfile());
        }
    }
}