package com.example.demo3;

public class Listings {
    private int id;
    private int user_id;
    private int car_brand_model_id;
    private String title;
    private String description;
    private float price;
    private int year;
    private int mileage;
    private TransmissionType transmission;
    private float engine_volume;
    private FuelTypes fuel_types;
    private BodyTypes body_type;
    private String color;
    private String vin;
    private boolean is_new;
    private StatusTypes status;

    public Listings(int id, int user_id, int car_brand_model_id, String title,
                    String description, float price, int year, int mileage, TransmissionType transmission,
                    float engine_volume, FuelTypes fuel_types, BodyTypes body_type, String color, String vin,
                    boolean is_new, StatusTypes status) {
        this.id = id;
        this.user_id = user_id;
        this.car_brand_model_id = car_brand_model_id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.year = year;
        this.mileage = mileage;
        this.transmission = transmission;
        this.engine_volume = engine_volume;
        this.fuel_types = fuel_types;
        this.body_type = body_type;
        this.color = color;
        this.vin = vin;
        this.is_new = is_new;
        this.status = status;
    }
}
enum TransmissionType {
    manual,
    automatic,
    robot,
    variator
}
enum FuelTypes{
    petrol,
    diesel,
    gas,
    electric,
    hybrid
}
enum BodyTypes{
    sedan,
    hatchback,
    suv,
    wagon,
    coupe,
    convertible
}
enum StatusTypes{
    active,
    sold,
    deleted
}