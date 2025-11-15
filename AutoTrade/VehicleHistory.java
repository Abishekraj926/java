import java.util.*;

public class VehicleHistory {

    private String accidents;
    private List<String> servicing;
    private Sellers owner;

    public VehicleHistory(String accidents, List<String> servicing, Sellers owner) {
        this.accidents = accidents;
        this.servicing = servicing;
        this.owner = owner;
    }

    public String getAccidents() {
        return accidents;
    }

    public void setAccidents(String accidents) {
        this.accidents = accidents;
    }

    public List<String> getServicing() {
        return servicing;
    }

    public void setServicing(List<String> servicing) {
        this.servicing = servicing;
    }

    public Sellers getOwner() {
        return owner;
    }

    public void setOwner(Sellers owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "VehicleHistory [accidents=" + accidents + ", servicing=" + servicing + ", owner=" + owner + "]";
    }

}
