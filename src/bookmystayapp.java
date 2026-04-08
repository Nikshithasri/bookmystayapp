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
    }

    void addRoom(String type, int count) {
        inventory.put(type, count);
    }

    int getAvailability(String type) throws InvalidBookingException {
        if (!inventory.containsKey(type)) {
            throw new InvalidBookingException("Invalid room type: " + type);
        }
        return inventory.get(type);
    }

    void decrement(String type) throws InvalidBookingException {
        int available = getAvailability(type);
        if (available <= 0) {
            throw new InvalidBookingException("No availability for room type: " + type);
        }
        inventory.put(type, available - 1);
    }
}

class BookingService {
    private int idCounter = 1;

    void bookRoom(String guestName, String roomType, RoomInventory inventory) throws InvalidBookingException {
        if (guestName == null || guestName.isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty");
        }

        int available = inventory.getAvailability(roomType);

        if (available <= 0) {
            throw new InvalidBookingException("Room not available: " + roomType);
        }

        String roomId = roomType.replaceAll(" ", "").toUpperCase() + "-" + idCounter++;

        inventory.decrement(roomType);

        System.out.println("Booking Confirmed | Guest: " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId);
    }
}

public class UseCase9ErrorHandlingValidation {
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        inventory.addRoom("Single Room", 1);
        inventory.addRoom("Double Room", 0);

        BookingService service = new BookingService();

        System.out.println("Book My Stay App - Version 9.1\n");

        try {
            service.bookRoom("Pooja", "Single Room", inventory);
            service.bookRoom("Rahul", "Double Room", inventory);
            service.bookRoom("", "Suite Room", inventory);
        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }

        System.out.println("\nSystem continues running safely...");
    }
}