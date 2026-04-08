import java.io.*;
import java.util.*;

class Reservation implements Serializable {
    String guestName;
    String roomType;
    String roomId;

    Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }

    void display() {
        System.out.println("Guest: " + guestName +
                ", Room Type: " + roomType +
                ", Room ID: " + roomId);
    }
}

class RoomInventory implements Serializable {
    private Map<String, Integer> inventory;

    RoomInventory() {
        inventory = new HashMap<>();
    }

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void setInventory(Map<String, Integer> data) {
        inventory = data;
    }

    Map<String, Integer> getInventory() {
        return inventory;
    }
}

class BookingHistory implements Serializable {
    private List<Reservation> history;

    BookingHistory() {
        history = new ArrayList<>();
    }

    void addReservation(Reservation r) {
        history.add(r);
    }

    List<Reservation> getAll() {
        return history;
    }
}

class PersistenceService {
    private static final String FILE_NAME = "booking_data.ser";

    void save(RoomInventory inventory, BookingHistory history) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(inventory);
            out.writeObject(history);
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    Object[] load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            RoomInventory inventory = (RoomInventory) in.readObject();
            BookingHistory history = (BookingHistory) in.readObject();
            System.out.println("Data loaded successfully.");
            return new Object[]{inventory, history};
        } catch (Exception e) {
            System.out.println("No previous data found. Starting fresh.");
            return null;
        }
    }
}

public class UseCase12DataPersistenceRecovery {
    public static void main(String[] args) {
        PersistenceService service = new PersistenceService();

        RoomInventory inventory;
        BookingHistory history;

        Object[] data = service.load();

        if (data != null) {
            inventory = (RoomInventory) data[0];
            history = (BookingHistory) data[1];
        } else {
            inventory = new RoomInventory();
            history = new BookingHistory();

            inventory.addRoom("Single Room", 2);
            inventory.addRoom("Double Room", 1);

            history.addReservation(new Reservation("Pooja", "Single Room", "SINGLEROOM-1"));
            history.addReservation(new Reservation("Rahul", "Double Room", "DOUBLEROOM-1"));
        }

        System.out.println("\nBook My Stay App - Version 12.1\n");

        System.out.println("Current Inventory:");
        for (String type : inventory.getInventory().keySet()) {
            System.out.println(type + ": " + inventory.getAvailability(type));
        }

        System.out.println("\nBooking History:");
        for (Reservation r : history.getAll()) {
            r.display();
        }

        service.save(inventory, history);
    }
}