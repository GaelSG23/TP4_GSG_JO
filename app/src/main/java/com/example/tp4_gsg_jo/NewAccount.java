package com.example.tp4_gsg_jo;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;

public class NewAccount extends AppCompatActivity {

    private DatabaseManager databaseManager;

    private EditText etNom;
    private EditText etCourriel;
    private EditText etMotDePasse;
    private EditText etTelephone;
    private EditText etAddresse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_account);

        // Initialisation de la base de données.
        databaseManager = new DatabaseManager(this);
        databaseManager.getWritableDatabase();

        setTitle("Inscription");

        // Initialisation des champs.
        etNom = findViewById(R.id.etNom);
        etCourriel = findViewById(R.id.etCourriel);
        etMotDePasse = findViewById(R.id.etMotDePasse);
        etTelephone = findViewById(R.id.etTelephone);
        etAddresse = findViewById(R.id.etAddress);

        Button btnInscrire = findViewById(R.id.btnInscrire);

        btnInscrire.setOnClickListener(v -> {

            if (!valider()) {
                return;
            }

            // Vérifie si le courriel existe déjà.
            String courriel = etCourriel.getText()
                    .toString().trim();

            if (databaseManager.emailExists(courriel)) {

                etCourriel.setError(
                        "Ce courriel est déjà utilisé"
                );

                etCourriel.requestFocus();
                return;
            }

            // Création du nouvel utilisateur.
            Client user = new Client(
                    etNom.getText().toString().trim(),
                    courriel,
                    etMotDePasse.getText().toString(),
                    etAddresse.getText().toString(),
                    etTelephone.getText().toString(),
                    0
            );

            //Insertion dans la base de données.
            if (databaseManager.insertUser(user)) {

                Toast.makeText(
                        this,
                        "Inscription réussie",
                        Toast.LENGTH_SHORT
                ).show();

                // Retour à l'écran de connexion.
                finish();

            } else {

                Toast.makeText(
                        this,
                        "Erreur lors de l'inscription",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    // Validation des informations saisies.
    private boolean valider() {

        String nom = etNom.getText().toString().trim();

        String courriel = etCourriel.getText()
                .toString().trim();

        String motDePasse = etMotDePasse.getText()
                .toString();

        if (nom.length() < 3) {

            etNom.setError(
                    "Le nom doit contenir au moins 3 caractères"
            );

            etNom.requestFocus();
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(courriel).matches()) {

            etCourriel.setError(
                    "Adresse courriel non valide"
            );

            etCourriel.requestFocus();
            return false;
        }

        if (motDePasse.length() < 6) {

            etMotDePasse.setError(
                    "Le mot de passe doit contenir au moins 6 caractères"
            );

            etMotDePasse.requestFocus();
            return false;
        }

        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (databaseManager != null) {
            databaseManager.close();
        }
    }
}
