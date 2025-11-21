package repo;

import domain.Car;
import  java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


public class CarsRepositoryDB implements IRepository<String, Car>{
    private String URL;
    private Connection connection = null;

    public CarsRepositoryDB(String URL) {
        this.URL = URL;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC Driver not found", e);
        }
    }

    private void openConnection() {
        try{
            if(connection == null || connection.isClosed())
                connection = DriverManager.getConnection(this.URL);
        } catch(SQLException ex){
            throw new RuntimeException(ex);
        }
    }

    private void closeConnection() {
        if(connection != null)
        {
            try{
                connection.close();
            }catch(SQLException ex){
                throw new RuntimeException(ex);
            }
        }
    }

    @Override
    public void add(String id, Car elem) throws RepositoryException{
        openConnection();
        try{
            PreparedStatement statement = connection.prepareStatement("INSERT INTO cars VALUES (?,?,?,?,?,?,?,?)");
            statement.setString(1, id);
            statement.setString(2, elem.getBrand());
            statement.setString(3, elem.getModel());
            statement.setString(4, elem.getColor());
            statement.setInt(5, elem.getCubicCapacity());
            statement.setInt(6, elem.getNrOfSeats());
            statement.setDouble(7, elem.getAvgFuelConsumption());
            statement.setDouble(8, elem.getPrice());
            statement.executeUpdate();
        }
        catch(SQLException ex){
            throw new RepositoryException(ex.getMessage());
        }
        finally {
            closeConnection();
        }
    }

    @Override
    public Optional<Car> delete(String id) {
        Optional<Car> deletedCar = findById(id);
        if (deletedCar.isPresent()) {
            openConnection();
            try {
                PreparedStatement statement = connection.prepareStatement("DELETE FROM cars WHERE id = ?");
                statement.setString(1, id);
                statement.executeUpdate();
            } catch (SQLException ex) {
                return Optional.empty();
            } finally {
                closeConnection();
            }
        }
        return deletedCar;
    }

    @Override
    public void modify(String id, Car elem) throws RepositoryException{
        openConnection();
        try{
            PreparedStatement statement = connection.prepareStatement(
                    "UPDATE cars SET brand = ?, model = ?, color = ?, cubicCapacity = ?, nrOfSeats = ?, avgFuelConsumption = ?, price = ? WHERE id = ?"
            );
            statement.setString(1, elem.getBrand());
            statement.setString(2, elem.getModel());
            statement.setString(3, elem.getColor());
            statement.setInt(4, elem.getCubicCapacity());
            statement.setInt(5, elem.getNrOfSeats());
            statement.setDouble(6, elem.getAvgFuelConsumption());
            statement.setDouble(7, elem.getPrice());
            statement.setString(8, id);
            statement.executeUpdate();
        }
        catch(SQLException ex){
            throw new RepositoryException(ex.getMessage());
        }
        finally {
            closeConnection();
        }
    }

    @Override
    public Optional<Car> findById(String id) {
        openConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM cars WHERE id = ?");
            statement.setString(1, id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                String brand = rs.getString(2);
                String model = rs.getString(3);
                String color = rs.getString(4);
                int cubicCapacity = rs.getInt(5);
                int nrOfSeats = rs.getInt(6);
                double avgFuelConsumption = rs.getDouble(7);
                double price = rs.getDouble(8);

                return Optional.of(new Car(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price));
            }
            return Optional.empty();
        } catch (SQLException ex) {
            return Optional.empty();
        } finally {
            closeConnection();
        }
    }

    @Override
    public Iterable<Car> getAll(){
        openConnection();
        try{
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM cars");
            ResultSet rs = statement.executeQuery();
            Map<String, Car> map = new HashMap<>();
            while(rs.next()) {
                String id = rs.getString(1);
                String brand = rs.getString(2);
                String model = rs.getString(3);
                String color = rs.getString(4);
                int cubicCapacity = rs.getInt(5);
                int nrOfSeats = rs.getInt(6);
                double avgFuelConsumption = rs.getDouble(7);
                double price = rs.getDouble(8);

                Car car = new Car(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
                map.put(id, car);
            }
            return map.values();
        } catch(SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        } finally {
            closeConnection();
        }
    }
}