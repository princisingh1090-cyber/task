import java.util.*;

public class HotelBookingSystem {

    static class Room {
        int roomNumber;
        String category;
        boolean booked;

        Room(int roomNumber, String category) {
            this.roomNumber = roomNumber;
            this.category = category;
            this.booked = false;
        }
    }

    static class Booking {
        String name;
        int roomNumber;
        String category;

        Booking(String name, int roomNumber, String category) {
            this.name = name;
            this.roomNumber = roomNumber;
            this.category = category;
        }
    }

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        int choice;

        do {
            System.out.println("\n--- HOTEL BOOKING SYSTEM ---");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Room r : rooms) {
                        if (!r.booked) {
                            System.out.println("Room: " + r.roomNumber + " Category: " + r.category);
                        }
                    }
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter room number: ");
                    int rno = sc.nextInt();

                    for (Room r : rooms) {
                        if (r.roomNumber == rno && !r.booked) {
                            r.booked = true;
                            bookings.add(new Booking(name, rno, r.category));

                            System.out.println("Payment processing...");
                            System.out.println("Room booked successfully!");
                            break;
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancel = sc.nextInt();

                    for (Room r : rooms) {
                        if (r.roomNumber == cancel) {
                            r.booked = false;
                        }
                    }

                    bookings.removeIf(b -> b.roomNumber == cancel);
                    System.out.println("Reservation cancelled");
                    break;

                case 4:
                    for (Booking b : bookings) {
                        System.out.println("Name: " + b.name +
                                " Room: " + b.roomNumber +
                                " Category: " + b.category);
                    }
                    break;

                case 5:
                    System.out.println("Exit");
                    break;
            }

        } while (choice != 5);
    }
}