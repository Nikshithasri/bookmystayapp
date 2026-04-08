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

    void display() {
        System.out.println("Guest: " + guestName +
                ", Room Type: " + roomType +
                ", Room ID: " + roomId);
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

        Map<String, Integer> countByType = new HashMap<>();

        for (Reservation r : reservations) {
            countByType.put(r.roomType, countByType.getOrDefault(r.roomType, 0) + 1);
        }

        System.out.println("\nBookings by Room Type:");
        for (String type : countByType.keySet()) {
            System.out.println(type + ": " + countByType.get(type));
        }
    }
}

public class UseCase8BookingHistoryReport {
    public static void main(String[] args) {
        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("Pooja", "Single Room", "SINGLEROOM-1"));
        history.addReservation(new Reservation("Rahul", "Double Room", "DOUBLEROOM-1"));
        history.addReservation(new Reservation("Anjali", "Suite Room", "SUITEROOM-1"));
        history.addReservation(new Reservation("Kiran", "Single Room", "SINGLEROOM-2"));

        System.out.println("Book My Stay App - Version 8.1\n");

        BookingReportService reportService = new BookingReportService();
        reportService.generateReport(history.getAllReservations());
    }
}