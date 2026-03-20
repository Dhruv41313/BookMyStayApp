import java.util.*;

class AddOnService {
    String name;
    double price;

    AddOnService(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class AddOnServiceManager {
    private Map<String, List<AddOnService>> serviceMap;

    AddOnServiceManager() {
        serviceMap = new HashMap<>();
    }

    void addService(String reservationId, AddOnService service) {
        serviceMap.putIfAbsent(reservationId, new ArrayList<>());
        serviceMap.get(reservationId).add(service);
    }

    double calculateTotal(String reservationId) {
        double total = 0;
        List<AddOnService> services = serviceMap.getOrDefault(reservationId, new ArrayList<>());
        for (AddOnService s : services) {
            total += s.price;
        }
        return total;
    }

    void displayServices(String reservationId) {
        List<AddOnService> services = serviceMap.getOrDefault(reservationId, new ArrayList<>());
        System.out.println("Services for Reservation " + reservationId + ":");
        for (AddOnService s : services) {
            System.out.println(s.name + " - $" + s.price);
        }
        System.out.println("Total Add-On Cost: $" + calculateTotal(reservationId) + "\n");
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        AddOnServiceManager manager = new AddOnServiceManager();

        String reservationId1 = "SINGLEROOM-1";
        String reservationId2 = "SUITEROOM-1";

        manager.addService(reservationId1, new AddOnService("Breakfast", 20));
        manager.addService(reservationId1, new AddOnService("WiFi", 10));

        manager.addService(reservationId2, new AddOnService("Airport Pickup", 50));
        manager.addService(reservationId2, new AddOnService("Extra Bed", 30));

        System.out.println("Hotel Booking System v7.0\n");

        manager.displayServices(reservationId1);
        manager.displayServices(reservationId2);
    }
}