import java.util.*;

class AddOnService {
    String name;
    double cost;

    AddOnService(String name, double cost) {
        this.name = name;
        this.cost = cost;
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

    double calculateTotalCost(String reservationId) {
        double total = 0;
        List<AddOnService> services = serviceMap.get(reservationId);
        if (services != null) {
            for (AddOnService s : services) {
                total += s.cost;
            }
        }
        return total;
    }

    void displayServices(String reservationId) {
        List<AddOnService> services = serviceMap.get(reservationId);
        if (services != null) {
            System.out.println("Services for Reservation ID: " + reservationId);
            for (AddOnService s : services) {
                System.out.println(s.name + " - " + s.cost);
            }
        }
    }
}

public class UseCase7AddOnServiceSelection {
    public static void main(String[] args) {
        AddOnServiceManager manager = new AddOnServiceManager();

        String reservationId1 = "SINGLEROOM-1";
        String reservationId2 = "SUITEROOM-1";

        manager.addService(reservationId1, new AddOnService("Breakfast", 200));
        manager.addService(reservationId1, new AddOnService("WiFi", 100));
        manager.addService(reservationId2, new AddOnService("Airport Pickup", 500));

        System.out.println("Book My Stay App - Version 7.1\n");

        manager.displayServices(reservationId1);
        System.out.println("Total Add-On Cost: " + manager.calculateTotalCost(reservationId1) + "\n");

        manager.displayServices(reservationId2);
        System.out.println("Total Add-On Cost: " + manager.calculateTotalCost(reservationId2));
    }
}