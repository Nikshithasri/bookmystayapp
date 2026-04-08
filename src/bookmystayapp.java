import java.util.*;

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class BookingRequestQueue {
    private Queue<Reservation> queue;

    BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    void addRequest(Reservation reservation) {
        queue.add(reservation);
    }

    Reservation getNextRequest() {
        return queue.poll();
    }

    boolean isEmpty() {
        return queue.isEmpty();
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

    void decrement(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }
}

class BookingService {
    private Set<String> allocatedRooms;
    private Map<String, Set<String>> roomAllocations;
    private int idCounter = 1;

    BookingService() {
        allocatedRooms = new HashSet<>();
        roomAllocations = new HashMap<>();
    }

    void processRequests(BookingRequestQueue queue, RoomInventory inventory) {
        while (!queue.isEmpty()) {
            Reservation r = queue.getNextRequest();

            if (inventory.getAvailability(r.roomType) > 0) {
                String roomId = generateRoomId(r.roomType);

                allocatedRooms.add(roomId);

                roomAllocations.putIfAbsent(r.roomType, new HashSet<>());
                roomAllocations.get(r.roomType).add(roomId);

                inventory.decrement(r.roomType);

                System.out.println("Booking Confirmed for " + r.guestName +
                        " | Room Type: " + r.roomType +
                        " | Room ID: " + roomId);
            } else {
                System.out.println("Booking Failed for " + r.guestName +
                        " | Room Type: " + r.roomType + " not available");
            }
        }
    }

    private String generateRoomId(String type) {
        String id;
        do {
            id = type.replaceAll(" ", "").toUpperCase() + "-" + idCounter++;
        } while (allocatedRooms.contains(id));
        return id;
    }
}

public class UseCase6RoomAllocationService {
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        inventory.addRoom("Single Room", 2);
        inventory.addRoom("Double Room", 1);
        inventory.addRoom("Suite Room", 1);

        BookingRequestQueue queue = new BookingRequestQueue();
        queue.addRequest(new Reservation("Pooja", "Single Room"));
        queue.addRequest(new Reservation("Rahul", "Single Room"));
        queue.addRequest(new Reservation("Anjali", "Single Room"));
        queue.addRequest(new Reservation("Kiran", "Suite Room"));

        System.out.println("Book My Stay App - Version 6.1\n");

        BookingService service = new BookingService();
        service.processRequests(queue, inventory);
    }
}