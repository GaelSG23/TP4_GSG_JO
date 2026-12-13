package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public abstract class BaseActivity extends AppCompatActivity {

    protected DrawerLayout drawerLayout;
    private NavigationView navView;

    protected abstract int getNavItemId();

    @Override
    public void setContentView(int layoutResID) {


        drawerLayout = (DrawerLayout) getLayoutInflater()
                .inflate(R.layout.activity_base, null);
        FrameLayout container = drawerLayout.findViewById(R.id.content_frame);
        getLayoutInflater().inflate(layoutResID, container, true);
        super.setContentView(drawerLayout);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        toolbar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));

        navView = findViewById(R.id.nav_view);
        navView.setCheckedItem(getNavItemId());
        mettreAJourMenu();
        navView.setNavigationItemSelectedListener(item -> {
            drawerLayout.closeDrawer(GravityCompat.START);
            openActivity(item.getItemId());
            return true;
        });


        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
            }
        });
    }

    private void openActivity(int itemId) {
        if (itemId == getNavItemId()) return;

        Class<?> target = null;
        if (itemId == R.id.nav_accueil)     target = Accueil.class;
        else if (itemId == R.id.nav_pizzas) target = Pizzas.class;
        else if (itemId == R.id.nav_profil) target = Profil.class;
        else if (itemId == R.id.nav_mes_commandes) target = Commandes.class;
        else if (itemId == R.id.nav_mes_points) target = Points.class;

        if (target != null) {
            Intent intent = new Intent(this, target);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_account) {
            startActivity(new Intent(this, Connexion.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void mettreAJourMenu() {
        if (navView == null) return;

        boolean connecte = Session.estConnecte(this);
        Menu menu = navView.getMenu();

        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            item.setVisible(connecte || item.getItemId() == R.id.nav_accueil);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        mettreAJourMenu();
    }
}