package models;

public class Bike extends Vehicle {

    private int engineCapacityCC;

    public Bike(String id,String brand,String model,double rate,int cc){
        super(id,brand,model,rate);

        if(cc <= 0)
            throw new IllegalArgumentException("CC must be positive");

        this.engineCapacityCC = cc;
    }

    public int getEngineCapacityCC(){
        return engineCapacityCC;
    }

    @Override
    public double calculateRentalCost(int days){
        return getBaseRatePerDay()*days + (engineCapacityCC*0.5*days);
    }

    @Override
    public String getExtraInfo(){
        return "Engine CC: " + engineCapacityCC;
    }
}
