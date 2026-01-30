package com.example.demo3;

public class CarBrandsModels {
    private int id;
    private String brand_name;
    private String model_name;
    private int year_start;
    private Object year_end;

    public CarBrandsModels() {
    }

    public CarBrandsModels(int id, String brand_name, String model_name, int year_start, Object year_end) {
        this.id = id;
        this.brand_name = brand_name;
        this.model_name = model_name;
        this.year_start = year_start;
        this.year_end = year_end;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrand_name() {
        return brand_name;
    }

    public void setBrand_name(String brand_name) {
        this.brand_name = brand_name;
    }

    public String getModel_name() {
        return model_name;
    }

    public void setModel_name(String model_name) {
        this.model_name = model_name;
    }

    public int getYear_start() {
        return year_start;
    }

    public void setYear_start(int year_start) {
        this.year_start = year_start;
    }

    public Object getYear_end() {
        return year_end;
    }

    public void setYear_end(Object year_end) {
        this.year_end = year_end;
    }
}
