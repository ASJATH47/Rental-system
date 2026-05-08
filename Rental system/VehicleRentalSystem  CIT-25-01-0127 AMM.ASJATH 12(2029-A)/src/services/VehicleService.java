package services;

import models.*;
import java.util.*;

public class VehicleService {

    private List<Vehicle> vehicles;
    private double totalIncome;
    private FileManager fileManager = new FileManager();

    public VehicleService(){
        vehicles = fileManager.load();
    }

    public void addVehicle(Vehicle v){
        if(searchVehicle(v.getVehicleId()) != null){
            System.out.println("Vehicle ID must be unique!");
            return;
        }

        vehicles.add(v);
        fileManager.save(vehicles);
        System.out.println("Vehicle added successfully.");
    }

    public void displayAll(){
        if(vehicles.isEmpty()){
            System.out.println("No vehicles available.");
            return;
        }

        for(Vehicle v:vehicles){
            v.displayDetails();
            System.out.println("----------------");
        }
    }

    public Vehicle searchVehicle(String id){
        for(Vehicle v:vehicles)
            if(v.getVehicleId().equalsIgnoreCase(id))
                return v;
        return null;
    }

    public void rent(String id,int days){

        if(days<=0){
            System.out.println("Days must be positive");
            return;
        }

        Vehicle v = searchVehicle(id);

        if(v==null){
            System.out.println("Vehicle not found");
            return;
        }

        try{
            double cost = v.calculateRentalCost(days);
            v.rent();
            totalIncome += cost;

            fileManager.save(vehicles);

            System.out.println("Rental cost = "+cost);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void returnRental(String id){

        Vehicle v = searchVehicle(id);

        if(v==null){
            System.out.println("Vehicle not found");
            return;
        }

        try{
            v.returnRental();
            fileManager.save(vehicles);
            System.out.println("Returned successfully");

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void showIncome(){
        System.out.println("Total income = "+totalIncome);
    }
}
