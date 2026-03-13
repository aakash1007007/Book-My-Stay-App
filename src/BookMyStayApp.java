import java.util.*;

class BookingRequest {
    String customerName;
    String roomType;

    BookingRequest(String customerName, String roomType) {
        this.customerName = customerName;
        this.roomType = roomType;
    }
}

public class BookMyStayApp {

    static Queue<BookingRequest> requestQueue = new LinkedList<>();
    static Map<String, Integer> inventory = new HashMap<>();
    static Map<String, Set<String>> allocatedRooms = new HashMap<>();
    static Set<String> usedRoomIds = new HashSet<>();

    static int roomCounter = 1;

    public static void main(String[] args) {

        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);

        allocatedRooms.put("Single", new HashSet<>());
        allocatedRooms.put("Double", new HashSet<>());
        allocatedRooms.put("Suite", new HashSet<>());

        requestQueue.add(new BookingRequest("Aakash", "Single"));
        requestQueue.add(new BookingRequest("Sampath", "Double"));
        requestQueue.add(new BookingRequest("Uday", "Single"));
        requestQueue.add(new BookingRequest("Harshith", "Suite"));

        processBookings();
    }

    public static void processBookings() {

        while (!requestQueue.isEmpty()) {

            BookingRequest request = requestQueue.poll();
            String type = request.roomType;

            System.out.println("Processing booking for: " + request.customerName);

            if (inventory.get(type) > 0) {

                String roomId = generateRoomId(type);

                allocatedRooms.get(type).add(roomId);
                usedRoomIds.add(roomId);

                inventory.put(type, inventory.get(type) - 1);

                System.out.println("Reservation Confirmed");
                System.out.println("Customer: " + request.customerName);
                System.out.println("Room Type: " + type);
                System.out.println("Room ID: " + roomId);

            } else {
                System.out.println("No rooms available for type: " + type);
            }
        }

        printReport();
    }

    public static String generateRoomId(String roomType) {

        String roomId;

        do {
            roomId = roomType.substring(0,1).toUpperCase() + roomCounter++;
        } while (usedRoomIds.contains(roomId));

        return roomId;
    }

    public static void printReport() {

        System.out.println("Final Room Allocation Report");

        for (String type : allocatedRooms.keySet()) {
            System.out.println(type + " Rooms: " + allocatedRooms.get(type));
        }

        System.out.println("Remaining Inventory: " + inventory);
    }
}