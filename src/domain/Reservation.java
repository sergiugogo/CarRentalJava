package domain;

import java.io.Serializable;

public class Reservation implements Identifiable, Serializable {
    private String id;
    private int startDate;
    private int endDate;
    private String carId;
    private String customerName;

    public Reservation(String id, int startDate, int endDate, String carId, String customerName){
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.carId = carId;
        this.customerName = customerName;
    }

    @Override
    public String getID(){return id;}
    @Override
    public void setID(String id){
        this.id = id;
    }

    public int getStartDate(){return startDate;}
    public void setStartDate(int startDate){this.startDate = startDate;}
    public int getEndDate(){return endDate;}
    public void setEndDate(int endDate){this.endDate = endDate;}
    public String getCarId(){return carId;}
    public void setCarId(String carId){this.carId = carId;}
    public String getCustomerName(){return customerName;}
    public void setCustomerName(String customerName){this.customerName = customerName;}

    @Override
    public String toString(){
        return this.getID() + " " + this.getStartDate() + " " + this.getEndDate() + " " + this.getCarId() + " " + this.getCustomerName();
    }
}
