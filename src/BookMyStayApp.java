import java.util.*;

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class RoomInventory {
    private HashMap<String, Integer> inventory;

    RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    void decrement(String roomType) {
        inventory.put(roomType, getAvailability(roomType) - 1);
    }
}

class BookingService {
    private Queue<Reservation> queue;
    private RoomInventory inventory;
    private HashMap<String, Set<String>> allocatedRooms;
    private int roomCounter = 1;

    BookingService(Queue<Reservation> queue, RoomInventory inventory) {
        this.queue = queue;
        this.inventory = inventory;
        this.allocatedRooms = new HashMap<>();
    }

    void processBookings() {
        while (!queue.isEmpty()) {
            Reservation r = queue.poll();
            String type = r.roomType;

            if (inventory.getAvailability(type) > 0) {
                String roomId = type.replace(" ", "").toUpperCase() + "-" + roomCounter++;

                allocatedRooms.putIfAbsent(type, new HashSet<>());

                if (!allocatedRooms.get(type).contains(roomId)) {
                    allocatedRooms.get(type).add(roomId);
                    inventory.decrement(type);

                    System.out.println("Booking Confirmed for " + r.guestName);
                    System.out.println("Room Type: " + type);
                    System.out.println("Allocated Room ID: " + roomId + "\n");
                }
            } else {
                System.out.println("Booking Failed for " + r.guestName + " (No availability)\n");
            }
        }
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        Queue<Reservation> queue = new LinkedList<>();
        queue.offer(new Reservation("Alice", "Single Room"));
        queue.offer(new Reservation("Bob", "Single Room"));
        queue.offer(new Reservation("Charlie", "Single Room"));
        queue.offer(new Reservation("David", "Suite Room"));

        RoomInventory inventory = new RoomInventory();
        BookingService bookingService = new BookingService(queue, inventory);

        System.out.println("Hotel Booking System v6.0\n");

        bookingService.processBookings();
    }
}