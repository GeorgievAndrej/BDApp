package com.example.bdapp;

public class Company {
    private int id;
    private String name;
    private String address;
    private double latitude;
    private double longitude;
    private String email;
    private String telephone;
    private String website;
    private int categoryIndustry;
    private int categoryFun;
    private int categoryEducation;
    private int categoryServices;

    public Company(int id, String name, String address, double latitude, double longitude,
                   String email, String telephone, String website,
                   int categoryIndustry, int categoryFun, int categoryEducation, int categoryServices) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.email = email;
        this.telephone = telephone;
        this.website = website;
        this.categoryIndustry = categoryIndustry;
        this.categoryFun = categoryFun;
        this.categoryEducation = categoryEducation;
        this.categoryServices = categoryServices;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public String getWebsite() { return website; }
    public int getCategoryIndustry() { return categoryIndustry; }
    public int getCategoryFun() { return categoryFun; }
    public int getCategoryEducation() { return categoryEducation; }
    public int getCategoryServices() { return categoryServices; }
}