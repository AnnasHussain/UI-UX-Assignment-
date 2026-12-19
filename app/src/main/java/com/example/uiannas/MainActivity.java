package com.example.uiannas;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.example.uiannas.fragments.AiAssistantFragment;
import com.example.uiannas.fragments.DashboardFragment;
import com.example.uiannas.fragments.FoodJournalFragment;
import com.example.uiannas.fragments.MealRecommendationsFragment;
import com.example.uiannas.fragments.SettingsFragment;
import com.example.uiannas.fragments.WeeklyOverviewFragment;
import com.example.uiannas.utils.PreferenceManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        PreferenceManager preferenceManager = new PreferenceManager(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
            this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Update Nav Header name
        View headerView = navigationView.getHeaderView(0);
        TextView tvHeaderName = headerView.findViewById(R.id.tvNavHeaderName);
        tvHeaderName.setText(preferenceManager.getUserName());

        if (savedInstanceState == null) {
            loadFragment(new DashboardFragment(), "NutriSense AI Dashboard");
            navigationView.setCheckedItem(R.id.nav_dashboard);
        }

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    onBackPressed();
                    setEnabled(true);
                }
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        String title = "NutriSense AI";

        int id = item.getItemId();
        if (id == R.id.nav_dashboard) {
            fragment = new DashboardFragment();
            title = "Dashboard";
        } else if (id == R.id.nav_recommendations) {
            fragment = new MealRecommendationsFragment();
            title = "Meal Recommendations";
        } else if (id == R.id.nav_journal) {
            fragment = new FoodJournalFragment();
            title = "Food Journal";
        } else if (id == R.id.nav_assistant) {
            fragment = new AiAssistantFragment();
            title = "AI Nutrition Assistant";
        } else if (id == R.id.nav_weekly) {
            fragment = new WeeklyOverviewFragment();
            title = "Weekly Overview";
        } else if (id == R.id.nav_settings) {
            fragment = new SettingsFragment();
            title = "Profile & Settings";
        }

        if (fragment != null) {
            loadFragment(fragment, title);
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    public void navigateToRecommendations() {
        loadFragment(new MealRecommendationsFragment(), "Meal Recommendations");
        NavigationView nav = findViewById(R.id.navigationView);
        nav.setCheckedItem(R.id.nav_recommendations);
    }

    private void loadFragment(Fragment fragment, String title) {
        getSupportFragmentManager().beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit();
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
        }
    }
}
