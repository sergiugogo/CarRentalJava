package repo;
import domain.Car;

import java.io.*;

public class CasRepositoryTextFile extends FileRepository<String, Car>{
    public CasRepositoryTextFile(String FileName) {
        super(FileName);
    }

    @Override
    public void readFromFile(){
        File file = new File(this.FileName);
        if (!file.exists()) {
            return;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(this.FileName))){
            String line = br.readLine();
            while(line != null) {
                String[] tokens = line.split(",");
                if (tokens.length == 8) {
                    String id = tokens[0];
                    String Brand = tokens[1];
                    String Model = tokens[2];
                    String Color = tokens[3];
                    int CubicCapacity = Integer.parseInt(tokens[4]);
                    int NrOfSeats = Integer.parseInt(tokens[5]);
                    double avgFuelConsumption = Double.parseDouble(tokens[6]);
                    double Price = Double.parseDouble(tokens[7]);

                    Car car = new Car(id, Brand, Model, Color, CubicCapacity, NrOfSeats, avgFuelConsumption, Price);
                    super.add(car.getID(), car);
                }
                line = br.readLine();
            }
        }catch (IOException e){
            throw new RuntimeException(e.getMessage());
        } catch (RepositoryException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void writeToFile() {
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(FileName))){
            for(Car c : elements.values()){
                bufferedWriter.write(c.getID() + "," + c.getBrand() + "," + c.getModel() + "," +
                        c.getColor() + "," + c.getCubicCapacity() + "," + c.getNrOfSeats() + "," +
                        c.getAvgFuelConsumption() + "," + c.getPrice() + "\n");
            }
        }catch (IOException e){
            throw new RuntimeException(e.getMessage());
        }
    }

}
