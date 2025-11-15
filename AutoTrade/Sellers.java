
import java.util.*;

public class Sellers {

    private int sellerId;
    List<Vehicles> vehicles;

    public Sellers(int sellerId, List<Vehicles> vehicles) {
        this.sellerId = sellerId;
        this.vehicles = vehicles;
    }

    public int getSellerId() {
        return sellerId;
    }

    public void setSellerId(int sellerId) {
        this.sellerId = sellerId;
    }

    public List<Vehicles> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicles> vehicles) {
        this.vehicles = vehicles;
    }

    @Override
    public String toString() {
        return "Sellers [sellerId=" + sellerId + ", vehicles=" + vehicles + "]";
    }

}
