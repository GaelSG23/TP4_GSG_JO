package com.example.tp4_gsg_jo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class Pizzas extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizzas);
        setTitle("Pizzas");
    }
    @Override
    protected int getNavItemId() {
        return R.id.nav_pizzas;
    }
}