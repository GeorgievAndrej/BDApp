package com.example.bdapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private EditText searchBar;
    private List<CategoryFragment> fragments = new ArrayList<>();
    private LocationManager locationManager;
    private static final int LOCATION_PERMISSION_REQUEST = 1;

    private final String[] TAB_TITLES = {"Services", "Fun", "Industry", "Education"};
    private final String[] CATEGORIES = {
            "category_services",
            "category_fun",
            "category_industry",
            "category_education"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        searchBar = findViewById(R.id.searchBar);

        for (String category : CATEGORIES) {
            fragments.add(CategoryFragment.newInstance(category));
        }

        ViewPagerAdapter adapter = new ViewPagerAdapter(this, fragments);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(TAB_TITLES[position]);
            switch (position) {
                case 0:
                    tab.setIcon(android.R.drawable.ic_menu_call);
                    break;
                case 1:
                    tab.setIcon(android.R.drawable.ic_menu_myplaces);
                    break;
                case 2:
                    tab.setIcon(android.R.drawable.ic_menu_manage);
                    break;
                case 3:
                    tab.setIcon(android.R.drawable.ic_menu_info_details);
                    break;
            }
        }).attach();

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int pos = viewPager.getCurrentItem();
                fragments.get(pos).filterList(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        requestLocationPermission();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Add Company")
                .setIcon(android.R.drawable.ic_menu_add)
                .setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == 1) {
            startActivity(new Intent(this, AddCompanyActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void requestLocationPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);
        } else {
            startLocationUpdates();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startLocationUpdates();
        }
    }

    private void startLocationUpdates() {
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER, 5000, 1,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location) {
                            checkNearbyCompanies(location);
                        }
                    }
            );
        }
    }

    private void checkNearbyCompanies(Location userLocation) {
        for (CategoryFragment fragment : fragments) {
            if (fragment.getCompanyList() != null) {
                for (Company company : fragment.getCompanyList()) {
                    Location companyLocation = new Location("");
                    companyLocation.setLatitude(company.getLatitude());
                    companyLocation.setLongitude(company.getLongitude());
                    float distance = userLocation.distanceTo(companyLocation);
                    if (distance < 50) {
                        Toast.makeText(MainActivity.this,
                                "You are near: " + company.getName(),
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }
        }
    }
}