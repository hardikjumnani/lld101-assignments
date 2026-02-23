import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Hostel Fee Calculator ===");
        BookingRequest req = new BookingRequest(LegacyRoomTypes.DOUBLE, List.of(AddOn.LAUNDRY, AddOn.MESS));
        FakeBookingRepo repo = new FakeBookingRepo();

        RoomTypeRegistry roomRegistry = new RoomTypeRegistry();
        roomRegistry.register(LegacyRoomTypes.SINGLE, 14000.0);
        roomRegistry.register(LegacyRoomTypes.DOUBLE, 15000.0);
        roomRegistry.register(LegacyRoomTypes.TRIPLE, 12000.0);

        AddOnRegistry addOnRegistry = new AddOnRegistry();
        addOnRegistry.register(AddOn.MESS, 1000.0);
        addOnRegistry.register(AddOn.LAUNDRY, 500.0);
        addOnRegistry.register(AddOn.GYM, 300.0);

        HostelFeeCalculator calc = new HostelFeeCalculator(repo, roomRegistry, addOnRegistry);
        calc.process(req);
    }
}
