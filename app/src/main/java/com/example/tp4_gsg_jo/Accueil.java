package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Accueil extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);
        setTitle("Acceuil");

        Button btnConnexion = findViewById(R.id.btnConnexion);
        Button btnInscription = findViewById(R.id.btnInscription);

        btnConnexion.setOnClickListener(v -> {
            Intent intentConnexion = new Intent(Accueil.this, Connexion.class);
            startActivity(intentConnexion);
        });

        btnInscription.setOnClickListener(v -> {
            Intent intentInscription = new Intent(Accueil.this, NewAccount.class);
            startActivity(intentInscription);
        });
    }
    @Override
    protected int getNavItemId() {
        return R.id.nav_accueil;
    }
}