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

    void display() {
        System.out.println("Reservation ID: " + reservationId +
                ", Guest: " + guestName +
                ", Room Type: " + roomType);
    }
}

class BookingHistory {
    private List<Reservation> history;

    BookingHistory() {
        history = new ArrayList<>();
    }

    void addReservation(Reservation reservation) {
        history.add(reservation);
    }

    List<Reservation> getAllReservations() {
        return history;
    }
}

class BookingReportService {
    void generateReport(List<Reservation> reservations) {
        System.out.println("Booking Report:\n");
        for (Reservation r : reservations) {
            r.display();
        }

        System.out.println("\nTotal Bookings: " + reservations.size());
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("SINGLEROOM-1", "Alice", "Single Room"));
        history.addReservation(new Reservation("DOUBLEROOM-1", "Bob", "Double Room"));
        history.addReservation(new Reservation("SUITEROOM-1", "Charlie", "Suite Room"));

        BookingReportService reportService = new BookingReportService();

        System.out.println("Hotel Booking System v8.0\n");

        reportService.generateReport(history.getAllReservations());
    }
}