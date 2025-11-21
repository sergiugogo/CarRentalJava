package repo;

import domain.Reservation;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ReservationRepositoryDB implements IRepository<String, Reservation> {
    private String URL;
    private Connection connection = null;

    public ReservationRepositoryDB(String URL) {
        this.URL = URL;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC Driver not found", e);
        }
    }

    private void openConnection() {
        try {
            if (connection == null || connection.isClosed())
                connection = DriverManager.getConnection(this.URL);
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    @Override
    public void add(String id, Reservation elem) throws RepositoryException {
        openConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("INSERT INTO reservations VALUES (?,?,?,?,?)");
            statement.setString(1, id);
            statement.setInt(2, elem.getStartDate());
            statement.setInt(3, elem.getEndDate());
            statement.setString(4, elem.getCarId());
            statement.setString(5, elem.getCustomerName());
            statement.executeUpdate();
        } catch (SQLException ex) {
            throw new RepositoryException(ex.getMessage());
        } finally {
            closeConnection();
        }
    }

    @Override
    public Optional<Reservation> delete(String id) {
        Optional<Reservation> deletedReservation = findById(id);
        if (deletedReservation.isPresent()) {
            openConnection();
            try {
                PreparedStatement statement = connection.prepareStatement("DELETE FROM reservations WHERE id = ?");
                statement.setString(1, id);
                statement.executeUpdate();
            } catch (SQLException ex) {
                return Optional.empty();
            } finally {
                closeConnection();
            }
        }
        return deletedReservation;
    }

    @Override
    public void modify(String id, Reservation elem) throws RepositoryException {
        openConnection();
        try {
            PreparedStatement statement = connection.prepareStatement(
                    "UPDATE reservations SET startDate = ?, endDate = ?, carId = ?, customerName = ? WHERE id = ?"
            );
            statement.setInt(1, elem.getStartDate());
            statement.setInt(2, elem.getEndDate());
            statement.setString(3, elem.getCarId());
            statement.setString(4, elem.getCustomerName());
            statement.setString(5, id);
            statement.executeUpdate();
        } catch (SQLException ex) {
            throw new RepositoryException(ex.getMessage());
        } finally {
            closeConnection();
        }
    }

    @Override
    public Optional<Reservation> findById(String id) {
        openConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM reservations WHERE id = ?");
            statement.setString(1, id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                int startDate = rs.getInt(2);
                int endDate = rs.getInt(3);
                String carId = rs.getString(4);
                String customerName = rs.getString(5);

                return Optional.of(new Reservation(id, startDate, endDate, carId, customerName));
            }
            return Optional.empty();
        } catch (SQLException ex) {
            return Optional.empty();
        } finally {
            closeConnection();
        }
    }

    @Override
    public Iterable<Reservation> getAll() {
        openConnection();
        try {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM reservations");
            ResultSet rs = statement.executeQuery();
            Map<String, Reservation> map = new HashMap<>();
            while (rs.next()) {
                String id = rs.getString(1);
                int startDate = rs.getInt(2);
                int endDate = rs.getInt(3);
                String carId = rs.getString(4);
                String customerName = rs.getString(5);

                Reservation reservation = new Reservation(id, startDate, endDate, carId, customerName);
                map.put(id, reservation);
            }
            return map.values();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        } finally {
            closeConnection();
        }
    }
}
