import java.util.*;

class Reservation {
    String guestName;
    String roomType;
    String roomId;

    Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

class RoomInventory {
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

    void increment(String type) {
        inventory.put(type, getAvailability(type) + 1);
    }

    void decrement(String type) {
        inventory.put(type, getAvailability(type) - 1);
    }
}

class BookingHistory {
    private Map<String, Reservation> bookings;

    BookingHistory() {
        bookings = new HashMap<>();
    }

    void addReservation(Reservation r) {
        bookings.put(r.roomId, r);
    }

    Reservation getReservation(String roomId) {
        return bookings.get(roomId);
    }

    void removeReservation(String roomId) {
        bookings.remove(roomId);
    }
}

class BookingService {
    private int idCounter = 1;

    Reservation book(String guestName, String roomType, RoomInventory inventory) {
        if (inventory.getAvailability(roomType) <= 0) {
            System.out.println("Booking Failed for " + guestName);
            return null;
        }

        String roomId = roomType.replaceAll(" ", "").toUpperCase() + "-" + idCounter++;
        inventory.decrement(roomType);

        System.out.println("Booking Confirmed | Guest: " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId);

        return new Reservation(guestName, roomType, roomId);
    }
}

class CancellationService {
    private Stack<String> rollbackStack;

    CancellationService() {
        rollbackStack = new Stack<>();
    }

    void cancel(String roomId, BookingHistory history, RoomInventory inventory) {
        Reservation r = history.getReservation(roomId);

        if (r == null) {
            System.out.println("Cancellation Failed: Invalid Room ID " + roomId);
            return;
        }

        rollbackStack.push(roomId);

        inventory.increment(r.roomType);

        history.removeReservation(roomId);

        System.out.println("Cancellation Successful | Room ID: " + roomId);
    }

    void showRollbackStack() {
        System.out.println("\nRollback Stack:");
        for (String id : rollbackStack) {
            System.out.println(id);
        }
    }
}

public class UseCase10BookingCancellation {
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        inventory.addRoom("Single Room", 2);

        BookingService bookingService = new BookingService();
        BookingHistory history = new BookingHistory();

        Reservation r1 = bookingService.book("Pooja", "Single Room", inventory);
        Reservation r2 = bookingService.book("Rahul", "Single Room", inventory);

        if (r1 != null) history.addReservation(r1);
        if (r2 != null) history.addReservation(r2);

        System.out.println("\nInventory After Booking: " + inventory.getAvailability("Single Room"));

        CancellationService cancelService = new CancellationService();
        cancelService.cancel(r2.roomId, history, inventory);

        System.out.println("Inventory After Cancellation: " + inventory.getAvailability("Single Room"));

        cancelService.showRollbackStack();
    }
}