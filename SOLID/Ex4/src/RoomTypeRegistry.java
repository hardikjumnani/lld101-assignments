import java.util.*;

public class RoomTypeRegistry {
    private final Map<Integer, Double> prices = new HashMap<>();

    public void register(int type, double price) {
        prices.put(type, price);
    }

    public double getPrice(int type) {
        return prices.getOrDefault(type, 16000.0);
    }
}
