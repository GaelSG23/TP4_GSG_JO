package com.example.tp4_gsg_jo;

import android.os.Bundle;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Patterns;
import android.widget.*;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;

public class NewAccount extends BaseActivity {

    private DatabaseManager databaseManager;
    private EditText etNom, etCourriel, etMotDePasse, etTelephone, etAddresse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_account);

        //Initialisation de la base de donnée
        databaseManager = new DatabaseManager( this );

        setTitle("Instription");

        etNom = findViewById(R.id.etNom);
        etCourriel = findViewById(R.id.etCourriel);
        etMotDePasse = findViewById(R.id.etMotDePasse);
        etTelephone = findViewById(R.id.etTelephone);
        etAddresse = findViewById(R.id.etAddress);

        Button btnInscrire = findViewById(R.id.btnInscrire);

        btnInscrire.setOnClickListener(v -> {
            if (!valider()) return;

            //Check is l'email exist deja dans la base de donnée
            String courriel = etCourriel.getText().toString().trim();
            if (databaseManager.emailExists(courriel)) {
                etCourriel.setError("Ce courriel est déjà utilisé");
                etCourriel.requestFocus();
                return;
            }

            //Crée l'utilisateur.
            Client user = new Client(
                    etNom.getText().toString().trim(),
                    courriel,
                    etMotDePasse.getText().toString(),
                    etAddresse.getText().toString(),
                    etTelephone.getText().toString(),
                    0);
            //Ajoute l'utilisateur a la base de données
            if (databaseManager.insertUser(user)) {
                Toast.makeText(this, "Inscription réussie", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de l'inscription", Toast.LENGTH_SHORT).show();
            }
        });
    }

    //Check is tout les infos entrée son valid pour la creation d'un utilisateur.
    private boolean valider() {
        String nom = etNom.getText().toString().trim();
        String courriel = etCourriel.getText().toString().trim();
        String motDePasse = etMotDePasse.getText().toString();

        if (nom.length() < 3) {
            etNom.setError("Le nom doit contenir au moins 3 caractères");
            etNom.requestFocus();
            return false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(courriel).matches()) {
            etCourriel.setError("Addresse courriel non valide");
            etCourriel.requestFocus();
            return false;
        }
        if (motDePasse.length() < 6) {
            etMotDePasse.setError("Le mot de passe doit contenir au moins 6 caractères");
            etMotDePasse.requestFocus();
            return false;
        }
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        databaseManager.close();
    }

    @Override
    protected int getNavItemId() {
        return R.id.nav_accueil;
    }
}