package models;

public class Car extends Vehicle {

    private int numberOfSeats;

    public Car(String id,String brand,String model,double rate,int seats){
        super(id,brand,model,rate);

        if(seats <= 0)
            throw new IllegalArgumentException("Seats must be positive");

        this.numberOfSeats = seats;
    }

    public int getNumberOfSeats(){
        return numberOfSeats;
    }

    @Override
    public double calculateRentalCost(int days){
        return getBaseRatePerDay()*days + (numberOfSeats*200*days);
    }

    @Override
    public String getExtraInfo(){
        return "Seats: " + numberOfSeats;
    }
}
