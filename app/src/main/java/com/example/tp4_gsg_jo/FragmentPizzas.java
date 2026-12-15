package com.example.tp4_gsg_jo;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Pizza;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class FragmentPizzas extends Fragment {

    private DatabaseManager databaseManager;
    private LinearLayout listePizzas;

    private int[] images = {
            R.drawable.fromage,
            R.drawable.pepperoni,
            R.drawable.margherita,
            R.drawable.mexicaine
    };

    public FragmentPizzas() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.activity_pizzas,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        requireActivity().setTitle(R.string.catalogue_title);

        listePizzas = view.findViewById(R.id.liste_pizzas);

        // Initialisation de la base de données.
        databaseManager = new DatabaseManager(requireContext());
        databaseManager.getWritableDatabase();
        databaseManager.initialiserCataloguePizzas();

        afficherCatalogue(databaseManager.getAllPizzas());
    }

    // Regroupe les tailles par sorte de pizza.
    private void afficherCatalogue(List<Pizza> pizzas) {

        listePizzas.removeAllViews();

        Map<String, List<Pizza>> produits = new LinkedHashMap<>();

        for (Pizza pizza : pizzas) {

            if (!produits.containsKey(pizza.getSorte())) {

                produits.put(
                        pizza.getSorte(),
                        new ArrayList<>()
                );
            }

            produits.get(pizza.getSorte()).add(pizza);
        }

        if (produits.isEmpty()) {

            TextView message = new TextView(requireContext());
            message.setText("Aucun produit disponible.");

            listePizzas.addView(message);
            return;
        }

        int index = 0;

        for (Map.Entry<String, List<Pizza>> produit
                : produits.entrySet()) {

            int imageRes = images[index % images.length];

            ajouterPizza(
                    produit.getKey(),
                    produit.getValue(),
                    imageRes
            );

            index++;
        }
    }

    // Affiche une pizza et ses differentes tailles.
    private void ajouterPizza(
            String nom,
            List<Pizza> pizzas,
            int imageRes) {

        final Pizza[] pizzaSelectionnee = {pizzas.get(0)};

        View vue = getLayoutInflater().inflate(
                R.layout.item_pizza,
                listePizzas,
                false
        );

        ImageView image = vue.findViewById(R.id.image_pizza);
        TextView titre = vue.findViewById(R.id.nom_pizza);
        TextView prix = vue.findViewById(R.id.prix_pizza);
        Spinner spinner = vue.findViewById(R.id.spinner_format);
        Button btnAjouter = vue.findViewById(R.id.btn_ajouter);

        image.setImageResource(imageRes);
        titre.setText(nom);

        // Animation image.
        GestureDetector detecteur = new GestureDetector(
                requireContext(),
                new CommonGestures(image)
        );

        image.setOnTouchListener(
                (v, event) -> detecteur.onTouchEvent(event)
        );

        List<String> variantes = new ArrayList<>();

        for(Pizza pizza : pizzas){

            variantes.add(pizza.getType());
        }

        // Affiche les tailles dans le Spinner.
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                variantes
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinner.setAdapter(adapter);

        //Modifie le prix lorsque la taille change.
        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        // Récupére la pizza correspondant à la taille.
                        pizzaSelectionnee[0] = pizzas.get(position);

                        // Actualise le prix.
                        prix.setText(String.format(
                                Locale.CANADA_FRENCH,
                                "%.2f $",
                                pizzaSelectionnee[0].getPrix()
                        ));
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );
        //Ajouter la taille sélectionnée au panier
        btnAjouter.setOnClickListener(v -> {

            if (pizzaSelectionnee[0] != null) {

                PanierManager.ajouter(
                        pizzaSelectionnee[0],
                        imageRes
                );

                Toast.makeText(
                        requireContext(),
                        nom + " ajouté à votre commande.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        listePizzas.addView(vue);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        listePizzas = null;

        if (databaseManager != null) {
            databaseManager.close();
            databaseManager = null;
        }
    }
}
