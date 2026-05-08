package services;

import models.*;
import java.io.*;
import java.util.*;

public class FileManager {

    private final String fileName = "vehicles.txt";

    public void save(List<Vehicle> vehicles) {

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){

            for(Vehicle v : vehicles){

                String type = v.getClass().getSimpleName();

                String extra =
                        v instanceof Car c ? String.valueOf(c.getNumberOfSeats())
                                : v instanceof Bike b ? String.valueOf(b.getEngineCapacityCC())
                                : String.valueOf(((Van)v).getCargoCapacityKg());

                writer.write(type + "," + v.getVehicleId()+","+
                        v.getBrand()+","+v.getModel()+","+
                        v.getBaseRatePerDay()+","+extra+","+v.isAvailable());

                writer.newLine();
            }

        }catch(IOException e){
            throw new RuntimeException("Saving failed",e);
        }
    }

    public List<Vehicle> load(){

        List<Vehicle> list = new ArrayList<>();
        File file = new File(fileName);

        if(!file.exists())
            return list;

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){

            String line;

            while((line = reader.readLine()) != null){

                String[] p = line.split(",");
                if(p.length != 7) continue;

                String type=p[0];
                String id=p[1];
                String brand=p[2];
                String model=p[3];
                double rate=Double.parseDouble(p[4]);
                boolean available=Boolean.parseBoolean(p[6]);

                Vehicle v = switch(type){
                    case "Car" -> new Car(id,brand,model,rate,Integer.parseInt(p[5]));
                    case "Bike" -> new Bike(id,brand,model,rate,Integer.parseInt(p[5]));
                    default -> new Van(id,brand,model,rate,Double.parseDouble(p[5]));
                };

                v.setAvailable(available);
                list.add(v);
            }

        }catch(IOException e){
            throw new RuntimeException("Loading failed",e);
        }

        return list;
    }
}
