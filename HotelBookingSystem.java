import java.util.ArrayList;
import java.util.Scanner;

// Room class
class Room {
    private int roomNumber;
    private String type; // Single, Double, Suite
    private boolean isAvailable;

    public Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isAvailable = true;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public boolean isAvailable() { return isAvailable; }

    public void bookRoom() { isAvailable = false; }
    public void freeRoom() { isAvailable = true; }

    @Override
    public String toString() {
        return "Room " + roomNumber + " | " + type + " | " + (isAvailable ? "Available" : "Booked");
    }
}

// Customer class
class Customer {
    private String name;
    private int customerId;
    private ArrayList<Integer> bookedRooms;

    public Customer(String name, int customerId) {
        this.name = name;
        this.customerId = customerId;
        bookedRooms = new ArrayList<>();
    }

    public String getName() { return name; }
    public int getCustomerId() { return customerId; }

    public void bookRoom(int roomNumber) { bookedRooms.add(roomNumber); }
    public void checkoutRoom(int roomNumber) { bookedRooms.remove(Integer.valueOf(roomNumber)); }

    public ArrayList<Integer> getBookedRooms() { return bookedRooms; }
}

// Main Hotel Booking System
public class HotelBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Customer> customers = new ArrayList<>();

        // Sample rooms
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(201, "Suite"));

        // Sample customers
        customers.add(new Customer("Alice", 1));
        customers.add(new Customer("Bob", 2));

        System.out.println("=== Welcome to Hotel Booking System ===");

        while(true){
            System.out.println("\n1. View Rooms  2. Book Room  3. Checkout Room  4. Customer Bookings  5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1: // View rooms
                    System.out.println("Rooms:");
                    for(Room r : rooms) System.out.println(r);
                    break;

                case 2: // Book room
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt(); sc.nextLine();
                    Customer currentCustomer = null;
                    for(Customer c : customers) if(c.getCustomerId() == cid) { currentCustomer = c; break; }

                    if(currentCustomer == null) { System.out.println("❌ Customer not found!"); break; }

                    System.out.print("Enter Room Number to book: ");
                    int roomNum = sc.nextInt(); sc.nextLine();
                    Room roomToBook = null;
                    for(Room r : rooms) if(r.getRoomNumber() == roomNum) { roomToBook = r; break; }

                    if(roomToBook == null) System.out.println("❌ Room not found!");
                    else if(roomToBook.isAvailable()) {
                        roomToBook.bookRoom();
                        currentCustomer.bookRoom(roomNum);
                        System.out.println("✅ Room booked successfully!");
                    } else System.out.println("❌ Room already booked!");
                    break;

                case 3: // Checkout room
                    System.out.print("Enter Customer ID: ");
                    cid = sc.nextInt(); sc.nextLine();
                    currentCustomer = null;
                    for(Customer c : customers) if(c.getCustomerId() == cid) { currentCustomer = c; break; }

                    if(currentCustomer == null) { System.out.println("❌ Customer not found!"); break; }

                    System.out.print("Enter Room Number to checkout: ");
                    roomNum = sc.nextInt(); sc.nextLine();
                    roomToBook = null;
                    for(Room r : rooms) if(r.getRoomNumber() == roomNum) { roomToBook = r; break; }

                    if(roomToBook == null) System.out.println("❌ Room not found!");
                    else {
                        roomToBook.freeRoom();
                        currentCustomer.checkoutRoom(roomNum);
                        System.out.println("✅ Room checked out successfully!");
                    }
                    break;

                case 4: // Customer bookings
                    System.out.print("Enter Customer ID: ");
                    cid = sc.nextInt(); sc.nextLine();
                    currentCustomer = null;
                    for(Customer c : customers) if(c.getCustomerId() == cid) { currentCustomer = c; break; }

                    if(currentCustomer != null) {
                        System.out.println("Booked Rooms: " + currentCustomer.getBookedRooms());
                    } else System.out.println("❌ Customer not found!");
                    break;

                case 5: // Exit
                    System.out.println("Thank you for using Hotel Booking System!");
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
