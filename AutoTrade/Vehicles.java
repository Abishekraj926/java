import java.util.*;

public class Vehicles {

    private int vehicleId;
    private String make;
    private String model;
    private String year;
    private double price;
    private double mileage;
    private VehicleHistory vehicleHistory;
    private boolean status = true;

    public Vehicles(int vehicleId, String make, String model, String year, double price, double mileage) {
        this.vehicleId = vehicleId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.mileage = mileage;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    @Override
    public String toString() {
        return "Vehicles [vehicleId=" + vehicleId + ", make=" + make + ", model=" + model + ", year=" + year
                + ", price=" + price + ", mileage=" + mileage + "]";
    }

}
