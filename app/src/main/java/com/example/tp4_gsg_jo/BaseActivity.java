
package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

public abstract class BaseActivity extends AppCompatActivity {

    protected DrawerLayout drawerLayout;
    private NavigationView navView;

    private int currentNavItemId;

    // Identifies the initial Fragment displayed by the Activity.
    protected abstract int getNavItemId();

    protected abstract Fragment getInitialFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // The Activity always loads the base layout.
        setContentView(R.layout.activity_base);

        drawerLayout = findViewById(R.id.drawer_layout);

        // Configure the Toolbar.
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        toolbar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START)
        );

        // Configure the Navigation Drawer.
        navView = findViewById(R.id.nav_view);

        // Restore the selected navigation item if necessary.
        if (savedInstanceState != null) {
            currentNavItemId = savedInstanceState.getInt(
                    "current_nav_item",
                    getNavItemId()
            );
        } else {
            currentNavItemId = getNavItemId();
        }

        navView.setCheckedItem(currentNavItemId);

        mettreAJourMenu();

        // Handle Navigation Drawer selections.
        navView.setNavigationItemSelectedListener(item -> {

            navigateTo(item.getItemId());

            drawerLayout.closeDrawer(GravityCompat.START);

            return true;
        });

        // Handle the Android back button.
        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        if (drawerLayout.isDrawerOpen(
                                GravityCompat.START)) {

                            drawerLayout.closeDrawer(
                                    GravityCompat.START
                            );

                        } else {

                            setEnabled(false);

                            getOnBackPressedDispatcher()
                                    .onBackPressed();

                            setEnabled(true);
                        }
                    }
                }
        );

        // Display the initial Fragment only when creating
        // the Activity for the first time.
        if (savedInstanceState == null) {

            loadFragment(getInitialFragment());

            navView.setCheckedItem(getNavItemId());
        }
    }

    // Navigate to a Fragment using its menu item ID.
    public void navigateTo(int itemId) {

        // Prevent unauthenticated users from accessing
        // restricted application pages.
        if (!Session.estConnecte(this)
                && itemId != R.id.nav_accueil) {

            itemId = R.id.nav_accueil;
        }

        // Don't reload the currently displayed Fragment.
        if (itemId == currentNavItemId) {
            return;
        }

        Fragment fragment = getFragment(itemId);

        if (fragment != null) {

            currentNavItemId = itemId;

            loadFragment(fragment);

            navView.setCheckedItem(itemId);
        }

        drawerLayout.closeDrawers();
    }

    @Nullable
    private static Fragment getFragment(int itemId) {
        Fragment fragment = null;

        if (itemId == R.id.nav_accueil) {
            fragment = new FragmentAccueil();

        } else if (itemId == R.id.nav_pizzas) {
            fragment = new FragmentPizzas();

        } else if (itemId == R.id.nav_profil) {
            fragment = new FragmentProfil();

        } else if (itemId == R.id.nav_mes_commandes) {
            fragment = new FragmentCommandes();

        } else if (itemId == R.id.nav_mes_points) {
            fragment = new FragmentPoints();
        }
        return fragment;
    }

    // Replace the current Fragment inside content_frame.
    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.content_frame, fragment)
                .setReorderingAllowed(true)
                .commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.menu_toolbar,
                menu
        );

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.action_account) {

            startActivity(
                    new Intent(this, Connexion.class)
            );

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Show or hide menu items depending on authentication.
    void mettreAJourMenu() {

        if (navView == null) {
            return;
        }

        boolean connecte = Session.estConnecte(this);

        Menu menu = navView.getMenu();

        for (int i = 0; i < menu.size(); i++) {

            MenuItem item = menu.getItem(i);

            item.setVisible(
                    connecte ||
                            item.getItemId() == R.id.nav_accueil
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        mettreAJourMenu();

        // Return to the home page if the user has logged out.
        if (!Session.estConnecte(this)
                && currentNavItemId != R.id.nav_accueil) {

            navigateTo(R.id.nav_accueil);
        }
    }

    //Preserve the selected menu item during Activity recreation.
    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putInt("current_nav_item", currentNavItemId);

        super.onSaveInstanceState(outState);
    }
}
