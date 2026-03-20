import java.io.*;
import java.util.*;

class Reservation implements Serializable {
    String reservationId;
    String guestName;
    String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class RoomInventory implements Serializable {
    private Map<String, Integer> inventory;

    RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    void decrement(String roomType) {
        inventory.put(roomType, inventory.getOrDefault(roomType, 0) - 1);
    }

    void increment(String roomType) {
        inventory.put(roomType, inventory.getOrDefault(roomType, 0) + 1);
    }

    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    void display() {
        System.out.println("Inventory State:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

class BookingHistory implements Serializable {
    private List<Reservation> reservations;

    BookingHistory() {
        reservations = new ArrayList<>();
    }

    void addReservation(Reservation r) {
        reservations.add(r);
    }

    List<Reservation> getReservations() {
        return reservations;
    }

    void display() {
        System.out.println("Booking History:");
        for (Reservation r : reservations) {
            System.out.println(r.reservationId + " - " + r.guestName + " - " + r.roomType);
        }
    }
}

class PersistenceService {
    private static final String FILE_NAME = "hotel_state.dat";

    static void saveState(RoomInventory inventory, BookingHistory history) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(inventory);
            oos.writeObject(history);
            System.out.println("System state saved successfully.\n");
        } catch (IOException e) {
            System.out.println("Failed to save system state: " + e.getMessage());
        }
    }

    static Object[] loadState() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            RoomInventory inventory = (RoomInventory) ois.readObject();
            BookingHistory history = (BookingHistory) ois.readObject();
            System.out.println("System state loaded successfully.\n");
            return new Object[]{inventory, history};
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load system state: " + e.getMessage());
            return null;
        }
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        Object[] state = PersistenceService.loadState();
        RoomInventory inventory;
        BookingHistory history;

        if (state != null) {
            inventory = (RoomInventory) state[0];
            history = (BookingHistory) state[1];
        } else {
            inventory = new RoomInventory();
            history = new BookingHistory();
        }

        System.out.println("Hotel Booking System v12.0\n");

        Reservation r1 = new Reservation("SINGLEROOM-1", "Alice", "Single Room");
        Reservation r2 = new Reservation("DOUBLEROOM-1", "Bob", "Double Room");

        history.addReservation(r1);
        history.addReservation(r2);

        inventory.decrement(r1.roomType);
        inventory.decrement(r2.roomType);

        inventory.display();
        System.out.println();
        history.display();

        PersistenceService.saveState(inventory, history);
    }
}