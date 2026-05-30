package com.example.bdapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Toolbar toolbar = findViewById(R.id.toolbarDetail);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        String name = getIntent().getStringExtra("name");
        String address = getIntent().getStringExtra("address");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");
        String website = getIntent().getStringExtra("website");
        double latitude = getIntent().getDoubleExtra("latitude", 0);
        double longitude = getIntent().getDoubleExtra("longitude", 0);
        int categoryIcon = getIntent().getIntExtra("categoryIcon", android.R.drawable.ic_menu_compass);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(name);
        }

        ImageView logo = findViewById(R.id.detailLogo);
        TextView tvName = findViewById(R.id.detailName);
        TextView tvAddress = findViewById(R.id.detailAddress);
        TextView tvPhone = findViewById(R.id.detailPhone);
        TextView tvEmail = findViewById(R.id.detailEmail);
        TextView tvWebsite = findViewById(R.id.detailWebsite);
        TextView tvLocation = findViewById(R.id.detailLocation);

        Glide.with(this).load(categoryIcon).into(logo);
        tvName.setText(name);
        tvAddress.setText(address);
        tvPhone.setText(phone);
        tvEmail.setText(email);
        tvWebsite.setText(website);
        tvLocation.setText("Lat: " + latitude + ", Lng: " + longitude);
    }
}