import java.util.ArrayList;
import java.util.Scanner;

// Class to represent a Room
class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }
}

// Main Hotel Management class
public class HotelManagement {
    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Hotel Management System");
        initializeRooms();

        int choice;
        do {
            showMenu();
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    displayRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    checkAvailability();
                    break;
                case 4:
                    System.out.println("Thank you for using Hotel Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter again.");
            }
        } while (choice != 4);
    }

    // Initialize some rooms
    public static void initializeRooms() {
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Single"));
        rooms.add(new Room(201, "Double"));
        rooms.add(new Room(202, "Double"));
        rooms.add(new Room(301, "Suite"));
    }

    // Show menu options
    public static void showMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Display all rooms");
        System.out.println("2. Book a room");
        System.out.println("3. Check room availability");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    // Display all rooms and their status
    public static void displayRooms() {
        System.out.println("\nRoom No\tType\tStatus");
        for (Room room : rooms) {
            System.out.println(room.roomNumber + "\t" + room.type + "\t" + (room.isBooked ? "Booked" : "Available"));
        }
    }

    // Book a room
    public static void bookRoom() {
        System.out.print("Enter room number to book: ");
        int roomNo = sc.nextInt();
        sc.nextLine();
        for (Room room : rooms) {
            if (room.roomNumber == roomNo) {
                if (!room.isBooked) {
                    room.isBooked = true;
                    System.out.println("Room " + roomNo + " booked successfully!");
                } else {
                    System.out.println("Room " + roomNo + " is already booked.");
                }
                return;
            }
        }
        System.out.println("Room number not found!");
    }

    // Check availability
    public static void checkAvailability() {
        System.out.println("\nAvailable rooms:");
        boolean found = false;
        for (Room room : rooms) {
            if (!room.isBooked) {
                System.out.println("Room " + room.roomNumber + " (" + room.type + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms available at the moment.");
        }
    }
}