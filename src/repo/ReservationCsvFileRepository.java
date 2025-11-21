package repo;

import domain.Reservation;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationCsvFileRepository extends FileRepository<String, Reservation> {

    public ReservationCsvFileRepository(String fileName) {
        super(fileName);
    }

    @Override
    public void readFromFile() {
        File file = new File(this.FileName);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(this.FileName))) {
            String line = br.readLine();
            while (line != null) {
                String[] tokens = line.split(",");
                if (tokens.length == 5) {
                    String id = tokens[0];
                    int startDate = Integer.parseInt(tokens[1]);
                    int endDate = Integer.parseInt(tokens[2]);
                    String carId = tokens[3];
                    String customerName = tokens[4];

                    Reservation reservation = new Reservation(id, startDate, endDate, carId, customerName);
                    super.add(reservation.getID(), reservation);
                }
                line = br.readLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        } catch (RepositoryException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void writeToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FileName))) {
            for (Reservation r : elements.values()) {
                bw.write(r.getID() + "," + r.getStartDate() + "," + r.getEndDate() + "," +
                        r.getCarId() + "," + r.getCustomerName() + "\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}
