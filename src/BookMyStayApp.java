import java.util.*;

class InvalidBookingException extends Exception {
    InvalidBookingException(String message) {
        super(message);
    }
}

class RoomInventory {
    private Map<String, Integer> inventory;

    RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0);
    }

    void validateRoomType(String roomType) throws InvalidBookingException {
        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }
    }

    void checkAvailability(String roomType) throws InvalidBookingException {
        int available = inventory.get(roomType);
        if (available <= 0) {
            throw new InvalidBookingException("No availability for: " + roomType);
        }
    }

    void bookRoom(String roomType) throws InvalidBookingException {
        validateRoomType(roomType);
        checkAvailability(roomType);

        int current = inventory.get(roomType);
        if (current - 1 < 0) {
            throw new InvalidBookingException("Inventory cannot be negative for: " + roomType);
        }

        inventory.put(roomType, current - 1);
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();

        String[] bookingRequests = {
                "Single Room",
                "Suite Room",
                "Deluxe Room"
        };

        System.out.println("Hotel Booking System v9.0\n");

        for (String request : bookingRequests) {
            try {
                System.out.println("Processing booking for: " + request);
                inventory.bookRoom(request);
                System.out.println("Booking successful for: " + request + "\n");
            } catch (InvalidBookingException e) {
                System.out.println("Booking failed: " + e.getMessage() + "\n");
            }
        }
    }
}