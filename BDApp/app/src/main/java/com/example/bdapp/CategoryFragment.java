package com.example.bdapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class CategoryFragment extends Fragment {

    private static final String ARG_CATEGORY = "category";
    private String category;
    private ListView listView;
    private CompanyAdapter adapter;
    private List<Company> companyList = new ArrayList<>();
    private List<Company> fullList = new ArrayList<>();

    public static CategoryFragment newInstance(String category) {
        CategoryFragment fragment = new CategoryFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString(ARG_CATEGORY);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);
        listView = view.findViewById(R.id.listView);
        adapter = new CompanyAdapter(getContext(), companyList, category);
        listView.setAdapter(adapter);
        loadCompanies();
        return view;
    }

    private void loadCompanies() {
        String url = "http://10.0.2.2:8080/bdapp/get_companies.php?category=" + category;
        RequestQueue queue = Volley.newRequestQueue(getContext());
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    companyList.clear();
                    fullList.clear();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            Company c = new Company(
                                    obj.getInt("id"),
                                    obj.getString("name"),
                                    obj.getString("address"),
                                    obj.getDouble("latitude"),
                                    obj.getDouble("longitude"),
                                    obj.getString("email"),
                                    obj.getString("telephone"),
                                    obj.getString("website"),
                                    obj.getInt("category_industry"),
                                    obj.getInt("category_fun"),
                                    obj.getInt("category_education"),
                                    obj.getInt("category_services")
                            );
                            companyList.add(c);
                            fullList.add(c);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    adapter.notifyDataSetChanged();
                },
                error -> error.printStackTrace()
        );
        queue.add(request);
    }

    public void filterList(String query) {
        companyList.clear();
        if (query.isEmpty()) {
            companyList.addAll(fullList);
        } else {
            for (Company c : fullList) {
                if (c.getName().toLowerCase().contains(query.toLowerCase())) {
                    companyList.add(c);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
    public List<Company> getCompanyList() {
        return fullList;
    }
    @Override
    public void onResume() {
        super.onResume();
        loadCompanies();
    }
}