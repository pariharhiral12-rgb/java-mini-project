import java.io.*;
import java.util.*;

public class HotelReservationSystem {
    static final String FILE_NAME = "bookings.txt";

    static class Room {
        int number;
        String category;
        double pricePerNight;

        Room(int number, String category, double pricePerNight) {
            this.number = number;
            this.category = category;
            this.pricePerNight = pricePerNight;
        }
    }

    static class Booking {
        String id;
        int roomNumber;
        String guestName;
        int nights;
        double totalAmount;

        Booking(String id, int roomNumber, String guestName, int nights, double totalAmount) {
            this.id = id;
            this.roomNumber = roomNumber;
            this.guestName = guestName;
            this.nights = nights;
            this.totalAmount = totalAmount;
        }

        String toLine() {
            return id + "|" + roomNumber + "|" + guestName + "|" + nights + "|" + totalAmount;
        }

        static Booking fromLine(String line) {
            String[] p = line.split("\\|");
            if (p.length != 5) return null;
            return new Booking(p[0], Integer.parseInt(p[1]), p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4]));
        }
    }

    static List<Room> rooms = List.of(
        new Room(101, "Standard", 1500),
        new Room(102, "Standard", 1500),
        new Room(201, "Deluxe", 2800),
        new Room(301, "Suite", 4500)
    );

    static List<Booking> loadBookings() {
        List<Booking> list = new ArrayList<>();
        File f = new File(FILE_NAME);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                Booking b = Booking.fromLine(line);
                if (b != null) list.add(b);
            }
        } catch (IOException ignored) {}
        return list;
    }

    static void saveBookings(List<Booking> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Booking b : list) pw.println(b.toLine());
        } catch (IOException e) {
            System.out.println("Error saving booking: " + e.getMessage());
        }
    }

    static boolean isBooked(int roomNumber, List<Booking> bookings) {
        return bookings.stream().anyMatch(b -> b.roomNumber == roomNumber);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Booking> bookings = loadBookings();

        while (true) {
            System.out.println("\n1. View Rooms  2. Book Room  3. Cancel Booking  4. View Bookings  5. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                for (Room r : rooms) {
                    String status = isBooked(r.number, bookings) ? "Booked" : "Available";
                    System.out.printf("Room %d | %-8s | INR %.0f/night | %s%n", r.number, r.category, r.pricePerNight, status);
                }
            } else if (choice.equals("2")) {
                System.out.print("Room number: ");
                int num = Integer.parseInt(sc.nextLine().trim());
                Room room = rooms.stream().filter(r -> r.number == num).findFirst().orElse(null);
                if (room == null || isBooked(num, bookings)) {
                    System.out.println("Room unavailable.");
                    continue;
                }
                System.out.print("Guest name: ");
                String guest = sc.nextLine().trim();
                System.out.print("Nights: ");
                int nights = Integer.parseInt(sc.nextLine().trim());
                double total = nights * room.pricePerNight;
                System.out.printf("Simulated payment of INR %.2f... Confirmed.%n", total);
                String id = "BK" + (1000 + new Random().nextInt(9000));
                bookings.add(new Booking(id, num, guest, nights, total));
                saveBookings(bookings);
                System.out.println("Booking ID: " + id);
            } else if (choice.equals("3")) {
                System.out.print("Booking ID to cancel: ");
                String id = sc.nextLine().trim();
                boolean removed = bookings.removeIf(b -> b.id.equalsIgnoreCase(id));
                saveBookings(bookings);
                System.out.println(removed ? "Booking cancelled." : "Booking ID not found.");
            } else if (choice.equals("4")) {
                if (bookings.isEmpty()) System.out.println("No bookings.");
                for (Booking b : bookings) {
                    System.out.printf("%s | Room %d | %s | %d nights | INR %.2f%n", b.id, b.roomNumber, b.guestName, b.nights, b.totalAmount);
                }
            } else if (choice.equals("5")) {
                break;
            }
        }
    }
}
