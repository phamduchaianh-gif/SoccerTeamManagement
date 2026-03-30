package com.example.soccerteammanagement;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.example.soccerteammanagement.Fragment.MatchesFragment;
import com.example.soccerteammanagement.Fragment.PlayersFragment;
import com.example.soccerteammanagement.Fragment.TeamsFragment;
import com.example.soccerteammanagement.data.DataRegistry;
import com.example.soccerteammanagement.interfaces.SearchableFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private BottomNavigationView bottomNav;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Data using Generic DataProvider (Requirement #3)
        DataRegistry.init();

        viewPager = findViewById(R.id.viewPager);
        bottomNav = findViewById(R.id.bottomNav);
        etSearch = findViewById(R.id.etSearch);

        setupNavigation();
        setupSearchLogic();
    }

    private void setupNavigation() {
        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull @Override public Fragment createFragment(int position) {
                switch (position) {
                    case 0: return new TeamsFragment();
                    case 1: return new PlayersFragment();
                    case 2: return new MatchesFragment();
                    default: return new TeamsFragment();
                }
            }
            @Override public int getItemCount() { return 3; }
        });

        // Use smoothScroll = false to avoid "glitchy" jumping when clicking bottom nav
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_teams) viewPager.setCurrentItem(0, false);
            else if (id == R.id.nav_players) viewPager.setCurrentItem(1, false);
            else if (id == R.id.nav_matches) viewPager.setCurrentItem(2, false);
            return true;
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                bottomNav.getMenu().getItem(position).setChecked(true);
            }
        });
    }

    private void setupSearchLogic() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Requirement: Search bar that uses lambdas for filtering (triggered in fragments)
                // Note: findFragmentByTag with "f" + position is the standard for FragmentStateAdapter
                Fragment currentFragment = getSupportFragmentManager().findFragmentByTag("f" + viewPager.getCurrentItem());
                if (currentFragment instanceof SearchableFragment) {
                    ((SearchableFragment) currentFragment).onSearch(s.toString().trim());
                }
            }
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });
    }
}
