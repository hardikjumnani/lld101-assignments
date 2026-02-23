import java.util.*;

public class HostelFeeCalculator {
    private final FakeBookingRepo repo;
    private final RoomTypeRegistry roomRegistry;
    private final AddOnRegistry addOnRegistry;

    public HostelFeeCalculator(FakeBookingRepo repo, RoomTypeRegistry roomRegistry, AddOnRegistry addOnRegistry) {
        this.repo = repo;
        this.roomRegistry = roomRegistry;
        this.addOnRegistry = addOnRegistry;
    }

    public void process(BookingRequest req) {
        Money monthly = calculateMonthly(req);
        Money deposit = new Money(5000.00);

        ReceiptPrinter.print(req, monthly, deposit);

        String bookingId = "H-" + (7000 + new Random(1).nextInt(1000));
        repo.save(bookingId, req, monthly, deposit);
    }

    private Money calculateMonthly(BookingRequest req) {
        double base = roomRegistry.getPrice(req.roomType);

        double add = 0.0;
        for (AddOn a : req.addOns) {
            add += addOnRegistry.getPrice(a);
        }

        return new Money(base + add);
    }
}
