package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class Commandes extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_commandes);
        setTitle("Mes Commandes");

        if (!Session.estConnecte(this)) {
            startActivity(new Intent(this, Accueil.class));
            finish();
            return;
        }
    }
    @Override
    protected int getNavItemId() {
        return R.id.nav_mes_commandes;
    }
}