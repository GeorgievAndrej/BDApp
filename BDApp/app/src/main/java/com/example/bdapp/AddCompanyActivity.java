package com.example.bdapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.HashMap;
import java.util.Map;
import androidx.appcompat.widget.Toolbar;

public class AddCompanyActivity extends AppCompatActivity {

    private EditText etName, etAddress, etLatitude, etLongitude, etEmail, etTelephone, etWebsite;
    private CheckBox cbIndustry, cbFun, cbEducation, cbServices;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_company);

        Toolbar toolbarAdd = findViewById(R.id.toolbarAdd);
        setSupportActionBar(toolbarAdd);
        toolbarAdd.setNavigationOnClickListener(v -> finish());

        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etLatitude = findViewById(R.id.etLatitude);
        etLongitude = findViewById(R.id.etLongitude);
        etEmail = findViewById(R.id.etEmail);
        etTelephone = findViewById(R.id.etTelephone);
        etWebsite = findViewById(R.id.etWebsite);
        cbIndustry = findViewById(R.id.cbIndustry);
        cbFun = findViewById(R.id.cbFun);
        cbEducation = findViewById(R.id.cbEducation);
        cbServices = findViewById(R.id.cbServices);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveCompany());
    }

    private void saveCompany() {
        String url = "http://10.0.2.2:8080/bdapp/add_company.php";
        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    Toast.makeText(this, "Company saved!", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(this, "Error saving!", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("name", etName.getText().toString());
                params.put("address", etAddress.getText().toString());
                params.put("latitude", etLatitude.getText().toString());
                params.put("longitude", etLongitude.getText().toString());
                params.put("email", etEmail.getText().toString());
                params.put("telephone", etTelephone.getText().toString());
                params.put("website", etWebsite.getText().toString());
                params.put("category_industry", cbIndustry.isChecked() ? "1" : "0");
                params.put("category_fun", cbFun.isChecked() ? "1" : "0");
                params.put("category_education", cbEducation.isChecked() ? "1" : "0");
                params.put("category_services", cbServices.isChecked() ? "1" : "0");
                return params;
            }
        };
        queue.add(request);
    }
}