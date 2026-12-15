
package com.example.tp4_gsg_jo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;

public class Connexion extends AppCompatActivity {

    private DatabaseManager databaseManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_connexion);

        // Initialisation de la base de données.
        databaseManager = new DatabaseManager(this);
        databaseManager.getWritableDatabase();

        setTitle("Connexion");

        EditText etEmail = findViewById(R.id.Email);
        EditText etPassword = findViewById(R.id.Password);

        Button btnConnecter = findViewById(R.id.connect);
        Button btnNew_account = findViewById(R.id.new_account);

        btnConnecter.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String motDePasse = etPassword.getText().toString();

            // Validation du courriel.
            if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email).matches()) {

                etEmail.setError("Adresse courriel non valide");
                etEmail.requestFocus();
                return;
            }

            // Validation du mot de passe.
            if (motDePasse.length() < 6) {

                etPassword.setError(
                        "Le mot de passe doit contenir au moins 6 caractères"
                );

                etPassword.requestFocus();
                return;
            }

            // Recherche du client dans la base de données.
            Client client = databaseManager
                    .findClientByEmailAndPassword(email, motDePasse);

            if (client == null) {

                Toast.makeText(
                        this,
                        "Impossible de trouver l'utilisateur.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Connexion de l'utilisateur.
            Session.connecter(this, client.getIdClient());

            Toast.makeText(
                    this,
                    "Connexion réussie!",
                    Toast.LENGTH_SHORT
            ).show();

            // Retourne à MainActivity.
            finish();
        });

        btnNew_account.setOnClickListener(v -> {

            // Ouvre l'Activity d'inscription.
            startActivity(
                    new android.content.Intent(
                            this,
                            NewAccount.class
                    )
            );
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (databaseManager != null) {
            databaseManager.close();
        }
    }
}
