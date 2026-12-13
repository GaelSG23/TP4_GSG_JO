package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;

public class Connexion extends BaseActivity {

    private DatabaseManager databaseManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_connexion);

        //Initialisation de la base de donnée
        databaseManager = new DatabaseManager( this );
        databaseManager.getWritableDatabase();
        setTitle("Connexion");

        EditText etEmail = findViewById(R.id.Email);
        EditText etPassword = findViewById(R.id.Password);

        Button btnConnecter = findViewById(R.id.connect);
        Button btnNew_account = findViewById(R.id.new_account);


        btnConnecter.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String motDePasse = etPassword.getText().toString();

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Addresse Courriel non valide");
                etEmail.requestFocus();
                return;
            }
            if (motDePasse.length() < 6) {
                etPassword.setError("Le mot de passe doit contenir au moins 6 caractères");
                etPassword.requestFocus();
                return;
            }

            //Utilise la methode du database manager pour trouver l'utilisateur correspondant.
            Client client = databaseManager.findClientByEmailAndPassword(email, motDePasse);
            if(client == null) {
                Toast.makeText(this, "Impossible de trouver l'utilisateur.", Toast.LENGTH_SHORT).show();
                return;
            }
            // after checking the username/password in your database
            Session.connecter(this, client.getIdClient());
            Intent intent = new Intent(this, Accueil.class);
            startActivity(intent);
            finish(); // so Back doesn't return to the login page
            startActivity(intent);
            finish();
        });

        btnNew_account.setOnClickListener(v -> {
            Intent intent = new Intent(Connexion.this, NewAccount.class);
            startActivity(intent);
        });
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