package app;

import models.*;
import services.VehicleService;
import java.util.Scanner;

public class RentalApp {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        VehicleService service = new VehicleService();

        while(true){

            System.out.println("\n==== Vehicle Rental System ====");
            System.out.println("1 Add Vehicle");
            System.out.println("2 View Vehicles");
            System.out.println("3 Rent Vehicle");
            System.out.println("4 Return Vehicle");
            System.out.println("5 Search Vehicle");
            System.out.println("6 View Income");
            System.out.println("7 Exit");
            System.out.print("Choice: ");

            int ch = readInt(sc);

            switch(ch){

                case 1 -> addFlow(sc,service);
                case 2 -> service.displayAll();
                case 3 -> {
                    System.out.print("ID: ");
                    String id=sc.nextLine();
                    System.out.print("Days: ");
                    int d=readInt(sc);
                    service.rent(id,d);
                }
                case 4 -> {
                    System.out.print("ID: ");
                    service.returnRental(sc.nextLine());
                }
                case 5 -> {
                    System.out.print("ID: ");
                    Vehicle v = service.searchVehicle(sc.nextLine());
                    if(v!=null) v.displayDetails();
                    else System.out.println("Not found");
                }
                case 6 -> service.showIncome();
                case 7 -> { System.out.println("Bye"); return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void addFlow(Scanner sc,VehicleService service){

        System.out.println("1 Car  2 Bike  3 Van");
        int t = readInt(sc);

        System.out.print("ID: ");
        String id=sc.nextLine();

        System.out.print("Brand: ");
        String brand=sc.nextLine();

        System.out.print("Model: ");
        String model=sc.nextLine();

        System.out.print("Rate: ");
        double rate=readDouble(sc);

        try{
            switch(t){
                case 1 -> {
                    System.out.print("Seats: ");
                    service.addVehicle(new Car(id,brand,model,rate,readInt(sc)));
                }
                case 2 -> {
                    System.out.print("CC: ");
                    service.addVehicle(new Bike(id,brand,model,rate,readInt(sc)));
                }
                case 3 -> {
                    System.out.print("Cargo: ");
                    service.addVehicle(new Van(id,brand,model,rate,readDouble(sc)));
                }
                default -> System.out.println("Invalid type");
            }
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    private static int readInt(Scanner sc){
        while(!sc.hasNextInt()){
            System.out.print("Enter number: ");
            sc.next();
        }
        int v=sc.nextInt();
        sc.nextLine();
        return v;
    }

    private static double readDouble(Scanner sc){
        while(!sc.hasNextDouble()){
            System.out.print("Enter number: ");
            sc.next();
        }
        double v=sc.nextDouble();
        sc.nextLine();
        return v;
    }
}
