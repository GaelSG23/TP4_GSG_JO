package com.example.tp4_gsg_jo;
import androidx.fragment.app.Fragment;

public class MainActivity extends BaseActivity {

    @Override
    protected int getNavItemId() {
        return R.id.nav_accueil;
    }

    @Override
    protected Fragment getInitialFragment() {
        return new FragmentAccueil();
    }
}
