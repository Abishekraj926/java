import java.util.*;

public class Dealers {

    private int dealerId;
    List<Sellers> seller;

    public Dealers(int dealerId, List<Sellers> seller) {
        this.dealerId = dealerId;
        this.seller = seller;
    }

    public int getDealerId() {
        return dealerId;
    }

    public void setDealerId(int dealerId) {
        this.dealerId = dealerId;
    }

    public List<Sellers> getSeller() {
        return seller;
    }

    public void setSeller(List<Sellers> seller) {
        this.seller = seller;
    }

    @Override
    public String toString() {
        return "Dealers [dealerId=" + dealerId + ", seller=" + seller + "]";
    }

}
