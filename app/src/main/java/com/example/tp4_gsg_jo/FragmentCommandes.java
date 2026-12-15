package com.example.tp4_gsg_jo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;
import com.example.tp4_gsg_jo.Database.Entities.Commande;

import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FragmentCommandes extends Fragment {

    private DatabaseManager databaseManager;
    private Client client;

    private LinearLayout lignesPanier;
    private TextView tvTotalPrix;
    private TextView tvPointsEconomie;
    private TextView tvTotalAvecPoints;

    private CheckBox cbUtiliserPoints;
    private Button btnAddToCart;

    private float montantRabais;
    private float pointsUtilises;

    public FragmentCommandes() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.activity_commandes,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        requireActivity().setTitle(R.string.cart_title);

        // Initialisation des composants.
        lignesPanier = view.findViewById(R.id.lignesPanier);
        tvTotalPrix = view.findViewById(R.id.tvTotalPrix);
        tvPointsEconomie = view.findViewById(R.id.tvPointsEconomie);
        tvTotalAvecPoints = view.findViewById(R.id.tvTotalAvecPoints);

        cbUtiliserPoints = view.findViewById(R.id.cbUtiliserPoints);
        btnAddToCart = view.findViewById(R.id.btnAddToCart);

        // Initialisation de la base de données.
        databaseManager = new DatabaseManager(requireContext());

        client = databaseManager.findClientById(
                Session.getId(requireContext())
        );

        // Vérifie si le client est connecté.
        if (client == null) {

            Toast.makeText(
                    requireContext(),
                    R.string.login_required,
                    Toast.LENGTH_SHORT
            ).show();

            ((BaseActivity) requireActivity())
                    .navigateTo(R.id.nav_accueil);

            return;
        }

        // Écoute les changements de la case des points.
        cbUtiliserPoints.setOnCheckedChangeListener(
                (buttonView, isChecked) -> actualiserTotaux()
        );

        // Bouton pour confirmer la commande.
        btnAddToCart.setOnClickListener(
                v -> confirmerCommande()
        );

        afficherPanier();
    }

    // Affiche les produits du panier.
    private void afficherPanier() {

        lignesPanier.removeAllViews();

        List<PanierManager.LignePanier> lignes =
                PanierManager.getLignes();

        if (lignes.isEmpty()) {

            TextView message = new TextView(requireContext());

            message.setText(R.string.cart_empty);

            lignesPanier.addView(message);

        } else {

            for (PanierManager.LignePanier ligne : lignes) {

                ajouterLignePanier(ligne);
            }
        }

        actualiserTotaux();
    }

    // Ajoute une ligne du panier à partir du XML.
    private void ajouterLignePanier(
            PanierManager.LignePanier ligne) {

        View vue = getLayoutInflater().inflate(
                R.layout.item_commande,
                lignesPanier,
                false
        );

        // Récupération des composants.
        ImageView image = vue.findViewById(R.id.image_commande);

        TextView nom = vue.findViewById(R.id.nom_commande);
        TextView prix = vue.findViewById(R.id.prix_commande);
        TextView total = vue.findViewById(R.id.total_commande);
        TextView quantite = vue.findViewById(R.id.quantite_commande);

        Button btnPlus = vue.findViewById(R.id.btn_plus);
        Button btnMoins = vue.findViewById(R.id.btn_moins);

        // Affichage des informations.
        image.setImageResource(ligne.getImageResId());

        nom.setText(ligne.getSorte() + " - " + ligne.getType());

        prix.setText(String.format(
                Locale.CANADA_FRENCH,
                "Prix : %.2f $",
                ligne.getPrix()
        ));

        total.setText(String.format(
                Locale.CANADA_FRENCH,
                "Total : %.2f $",
                ligne.getTotal()
        ));

        quantite.setText(String.valueOf(ligne.getQuantite()));

        // Augmente la quantité.
        btnPlus.setOnClickListener(v -> {

            PanierManager.augmenter(ligne.getCle());

            afficherPanier();
        });

        // Diminue la quantité.
        btnMoins.setOnClickListener(v -> {

            PanierManager.diminuer(ligne.getCle());

            afficherPanier();
        });

        lignesPanier.addView(vue);
    }

    // Calcule les montants et les économies.
    private void actualiserTotaux() {

        float sousTotal = PanierManager.getTotal();

        montantRabais = 0f;
        pointsUtilises = 0f;

        if (cbUtiliserPoints.isChecked()
                && client != null
                && client.getPoints() > 0) {

            float valeurPoints = (client.getPoints() / 100f) * 0.75f;

            montantRabais = Math.min(sousTotal, valeurPoints);

            pointsUtilises = Math.min(
                    client.getPoints(),
                    (float) Math.ceil(
                            (montantRabais / 0.75f) * 100f - 0.0001f
                    )
            );
        }

        float totalApresPoints = Math.max(
                0f,
                sousTotal - montantRabais
        );

        // Mise à jour des montants affichés.
        tvTotalPrix.setText(
                getString(R.string.total_price, sousTotal)
        );

        tvPointsEconomie.setText(
                getString(R.string.savings, montantRabais)
        );

        tvTotalAvecPoints.setText(
                getString(R.string.total_with_points, totalApresPoints)
        );

        btnAddToCart.setEnabled(!PanierManager.estVide());
    }

    // Demand une confirmation avant de commander.
    private void confirmerCommande() {

        if (PanierManager.estVide()) {

            Toast.makeText(
                    requireContext(),
                    R.string.invalid_order,
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        new AlertDialog.Builder(requireContext())

                .setTitle(R.string.order_confirmation_title)

                .setMessage(R.string.order_confirmation_message)

                .setNegativeButton("NON", (dialog, which) ->
                        dialog.dismiss()
                )

                .setPositiveButton("OUI", (dialog, which) ->
                        enregistrerCommande()
                )

                .show();
    }

    // Enregistre la commande et les points du client.
    private void enregistrerCommande() {

        float montantCommande = PanierManager.getTotal();

        float montantPaye = Math.max(
                0f,
                montantCommande - montantRabais
        );

        // Chaque 10 $ dépensés donnent 100 points.
        // Chaque dollar dépensé rapporte 10 points.
        float pointsGagnes = Math.round(montantCommande * 10f);

        float nouveauSolde = Math.max(
                0f,
                client.getPoints() - pointsUtilises
        ) + pointsGagnes;

        // Construit la description de la command
        StringBuilder contenu = new StringBuilder();

        for (PanierManager.LignePanier ligne
                : PanierManager.getLignes()) {

            if (contenu.length() > 0) {
                contenu.append("; ");
            }

            contenu.append(ligne.getSorte())
                    .append(" - ")
                    .append(ligne.getType())
                    .append(" x")
                    .append(ligne.getQuantite());
        }

        // Créer la commande.
        Commande commande = new Commande(
                client.getIdClient(),
                client.getNom(),
                contenu.toString(),
                montantPaye,
                new Date()
        );

        // Enregistre dans la base de données.
        boolean succes = databaseManager.enregistrerCommandeEtPoints(
                commande,
                client.getIdClient(),
                nouveauSolde
        );

        if (succes) {

            //Vide le panier.
            PanierManager.vider();

            // Recharge le client avec ses nouveaux points
            client = databaseManager.findClientById(
                    client.getIdClient()
            );

            cbUtiliserPoints.setChecked(false);

            afficherPanier();

            Toast.makeText(
                    requireContext(),
                    "Commande réussie ! Points gagnés : "
                            + (int) pointsGagnes
                            + " | Nouveau solde : "
                            + (int) client.getPoints(),
                    Toast.LENGTH_LONG
            ).show();

        } else {

            Toast.makeText(
                    requireContext(),
                    R.string.order_error,
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        // Libérer les références aux composants.
        lignesPanier = null;
        tvTotalPrix = null;
        tvPointsEconomie = null;
        tvTotalAvecPoints = null;
        cbUtiliserPoints = null;
        btnAddToCart = null;

        if (databaseManager != null) {
            databaseManager.close();
            databaseManager = null;
        }
    }
}
