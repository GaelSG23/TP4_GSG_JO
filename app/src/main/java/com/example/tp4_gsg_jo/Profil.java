package com.example.tp4_gsg_jo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class Profil extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);
        setTitle("Profil");
    }

    @Override
    protected int getNavItemId() {
        return R.id.nav_profil;
    }
}