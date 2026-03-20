import java.util.*;

class Reservation {
    String reservationId;
    String guestName;
    String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class RoomInventory {
    private Map<String, Integer> inventory;

    RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    void increment(String roomType) {
        inventory.put(roomType, inventory.getOrDefault(roomType, 0) + 1);
    }

    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}

class BookingHistory {
    private List<Reservation> confirmedReservations;

    BookingHistory() {
        confirmedReservations = new ArrayList<>();
    }

    void addReservation(Reservation r) {
        confirmedReservations.add(r);
    }

    boolean removeReservation(String reservationId) {
        return confirmedReservations.removeIf(r -> r.reservationId.equals(reservationId));
    }

    boolean exists(String reservationId) {
        return confirmedReservations.stream()
                .anyMatch(r -> r.reservationId.equals(reservationId));
    }

    void display() {
        for (Reservation r : confirmedReservations) {
            System.out.println("Reservation ID: " + r.reservationId +
                    ", Guest: " + r.guestName +
                    ", Room Type: " + r.roomType);
        }
    }
}

class CancellationService {
    private RoomInventory inventory;
    private BookingHistory history;
    private Stack<String> rollbackStack;

    CancellationService(RoomInventory inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
        this.rollbackStack = new Stack<>();
    }

    void cancelBooking(String reservationId, String roomType) {
        if (!history.exists(reservationId)) {
            System.out.println("Cancellation failed: Reservation does not exist - " + reservationId + "\n");
            return;
        }

        history.removeReservation(reservationId);
        rollbackStack.push(reservationId);
        inventory.increment(roomType);

        System.out.println("Booking cancelled successfully: " + reservationId + "\n");
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();

        Reservation r1 = new Reservation("SINGLEROOM-1", "Alice", "Single Room");
        Reservation r2 = new Reservation("DOUBLEROOM-1", "Bob", "Double Room");

        history.addReservation(r1);
        history.addReservation(r2);

        CancellationService cancellationService = new CancellationService(inventory, history);

        System.out.println("Hotel Booking System v10.0\n");

        history.display();
        System.out.println();

        cancellationService.cancelBooking("SINGLEROOM-1", "Single Room");
        cancellationService.cancelBooking("SUITEROOM-1", "Suite Room"); // invalid

        System.out.println("Current Booking History:\n");
        history.display();

        System.out.println("\nCurrent Inventory Availability:");
        System.out.println("Single Room: " + inventory.getAvailability("Single Room"));
        System.out.println("Double Room: " + inventory.getAvailability("Double Room"));
        System.out.println("Suite Room: " + inventory.getAvailability("Suite Room"));
    }
}