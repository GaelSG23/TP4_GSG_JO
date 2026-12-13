package com.example.tp4_gsg_jo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class Commandes extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_commandes);
        setTitle("Mes Commandes");
    }
    @Override
    protected int getNavItemId() {
        return R.id.nav_mes_commandes;
    }
}