package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class Profil extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);
        setTitle("Profil");

        if (!Session.estConnecte(this)) {
            startActivity(new Intent(this, Accueil.class));
            finish();
            return;
        }
    }

    @Override
    protected int getNavItemId() {
        return R.id.nav_profil;
    }
}