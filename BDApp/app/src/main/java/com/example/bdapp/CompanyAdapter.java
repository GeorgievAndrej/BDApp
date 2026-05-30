package com.example.bdapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import java.util.List;

public class CompanyAdapter extends ArrayAdapter<Company> {

    private Context context;
    private List<Company> companies;
    private String currentCategory;

    public CompanyAdapter(Context context, List<Company> companies, String category) {
        super(context, 0, companies);
        this.context = context;
        this.companies = companies;
        this.currentCategory = category;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_company, parent, false);
        }

        Company company = companies.get(position);

        ImageView logo = convertView.findViewById(R.id.companyLogo);
        TextView name = convertView.findViewById(R.id.companyName);
        TextView phone = convertView.findViewById(R.id.companyPhone);

        name.setText(company.getName());
        phone.setText(company.getTelephone());

        int categoryIcon;
        switch (currentCategory) {
            case "category_services":
                categoryIcon = android.R.drawable.ic_menu_call;
                break;
            case "category_fun":
                categoryIcon = android.R.drawable.ic_menu_myplaces;
                break;
            case "category_industry":
                categoryIcon = android.R.drawable.ic_menu_manage;
                break;
            case "category_education":
                categoryIcon = android.R.drawable.ic_menu_info_details;
                break;
            default:
                categoryIcon = android.R.drawable.ic_menu_compass;
                break;
        }

        final int finalCategoryIcon = categoryIcon;

        Glide.with(context)
                .load(categoryIcon)
                .into(logo);

        convertView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("name", company.getName());
            intent.putExtra("address", company.getAddress());
            intent.putExtra("phone", company.getTelephone());
            intent.putExtra("email", company.getEmail());
            intent.putExtra("website", company.getWebsite());
            intent.putExtra("latitude", company.getLatitude());
            intent.putExtra("longitude", company.getLongitude());
            intent.putExtra("categoryIcon", finalCategoryIcon);
            context.startActivity(intent);
        });

        return convertView;
    }

    public void updateList(List<Company> newList) {
        companies.clear();
        companies.addAll(newList);
        notifyDataSetChanged();
    }
}