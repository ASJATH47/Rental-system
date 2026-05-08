package models;

public abstract class Vehicle {

    private String vehicleId;
    private String brand;
    private String model;
    private double baseRatePerDay;
    private boolean isAvailable;

    public Vehicle(String vehicleId, String brand, String model, double baseRatePerDay) {

        if(vehicleId == null || vehicleId.isBlank())
            throw new IllegalArgumentException("Vehicle ID cannot be empty");

        if(baseRatePerDay <= 0)
            throw new IllegalArgumentException("Rate must be positive");

        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.baseRatePerDay = baseRatePerDay;
        this.isAvailable = true;
    }

    public String getVehicleId(){ return vehicleId; }
    public String getBrand(){ return brand; }
    public String getModel(){ return model; }
    public double getBaseRatePerDay(){ return baseRatePerDay; }
    public boolean isAvailable(){ return isAvailable; }

    public void setAvailable(boolean available){
        isAvailable = available;
    }

    public void rent(){
        if(!isAvailable)
            throw new IllegalStateException("Vehicle already rented");
        isAvailable = false;
    }

    public void returnRental(){
        if(isAvailable)
            throw new IllegalStateException("Vehicle not rented");
        isAvailable = true;
    }

    public void displayDetails(){
        System.out.println("ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Rate: " + baseRatePerDay);
        System.out.println("Available: " + (isAvailable ? "Yes":"No"));
        System.out.println(getExtraInfo());
    }

    public abstract double calculateRentalCost(int days);


    public abstract String getExtraInfo();
}
