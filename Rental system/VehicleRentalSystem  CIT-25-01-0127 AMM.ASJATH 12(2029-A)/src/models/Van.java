package models;

public class Van extends Vehicle {

    private double cargoCapacityKg;

    public Van(String id,String brand,String model,double rate,double kg){
        super(id,brand,model,rate);

        if(kg <= 0)
            throw new IllegalArgumentException("Cargo must be positive");

        this.cargoCapacityKg = kg;
    }

    public double getCargoCapacityKg(){
        return cargoCapacityKg;
    }

    @Override
    public double calculateRentalCost(int days){
        return getBaseRatePerDay()*days + (cargoCapacityKg*0.2*days);
    }

    @Override
    public String getExtraInfo(){
        return "Cargo Capacity: " + cargoCapacityKg + " kg";
    }
}
