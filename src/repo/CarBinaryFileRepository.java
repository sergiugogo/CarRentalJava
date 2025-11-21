package repo;

import domain.Car;

import java.io.*;
import java.util.Map;

public class CarBinaryFileRepository extends FileRepository<String, Car> {

    public CarBinaryFileRepository(String FileName) {
        super(FileName);
    }

    @Override
    protected void readFromFile() {
        File file = new File(FileName);
        if (!file.exists() || file.length() == 0) {
            return;
        }

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FileName));
            this.elements = (Map<String, Car>)ois.readObject();
            ois.close();
        }catch(IOException e){
            throw new RuntimeException(e);
        }catch (ClassNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void writeToFile() {
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.FileName));
            oos.writeObject(this.elements);
            oos.close();
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
