import java.util.*;

public class AddOnRegistry {
    private final Map<AddOn, Double> prices = new HashMap<>();

    public void register(AddOn addOn, double price) {
        prices.put(addOn, price);
    }

    public double getPrice(AddOn addOn) {
        return prices.getOrDefault(addOn, 0.0);
    }
}
