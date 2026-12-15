package com.example.tp4_gsg_jo;

import com.example.tp4_gsg_jo.Database.Entities.Pizza;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Panier temporaire partagé par Pizzas et Commandes Fragments.
 * un fois confirmé, la commande est sauvegardé dans la bd.
 */
public final class PanierManager {

    private static final Map<String, LignePanier> LIGNES = new LinkedHashMap<>();

    private PanierManager() {
    }

    public static void ajouter(Pizza pizza, int imageResId) {
        String key = creerCle(pizza.getSorte(), pizza.getType());
        LignePanier ligne = LIGNES.get(key);

        if (ligne == null) {
            LIGNES.put(key, new LignePanier(
                    key,
                    pizza.getSorte(),
                    pizza.getType(),
                    pizza.getPrix(),
                    imageResId,
                    1
            ));
        } else {
            ligne.quantite++;
        }
    }

    public static void augmenter(String key) {
        LignePanier ligne = LIGNES.get(key);
        if (ligne != null) {
            ligne.quantite++;
        }
    }

    public static void diminuer(String key) {
        LignePanier ligne = LIGNES.get(key);
        if (ligne == null) {
            return;
        }

        ligne.quantite--;
        if (ligne.quantite <= 0) {
            LIGNES.remove(key);
        }
    }

    public static List<LignePanier> getLignes() {
        return new ArrayList<>(LIGNES.values());
    }

    public static float getTotal() {
        float total = 0f;
        for (LignePanier ligne : LIGNES.values()) {
            total += ligne.getTotal();
        }
        return total;
    }

    public static boolean estVide() {
        return LIGNES.isEmpty();
    }

    public static void vider() {
        LIGNES.clear();
    }

    private static String creerCle(String sorte, String type) {
        return sorte + "|" + type;
    }

    public static class LignePanier {
        private final String cle;
        private final String sorte;
        private final String type;
        private final float prix;
        private final int imageResId;
        private int quantite;

        LignePanier(String cle, String sorte, String type,
                    float prix, int imageResId, int quantite) {
            this.cle = cle;
            this.sorte = sorte;
            this.type = type;
            this.prix = prix;
            this.imageResId = imageResId;
            this.quantite = quantite;
        }

        public String getCle() {
            return cle;
        }

        public String getSorte() {
            return sorte;
        }

        public String getType() {
            return type;
        }

        public float getPrix() {
            return prix;
        }

        public int getImageResId() {
            return imageResId;
        }

        public int getQuantite() {
            return quantite;
        }

        public float getTotal() {
            return prix * quantite;
        }
    }
}
