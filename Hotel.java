import java.util.ArrayList;

public class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();

   
    public void addRoom(Room r) {
        rooms.add(r);
        System.out.println("Room Added Successfully.");
    }

   
    public void viewAvailableRooms() {
        boolean found = false;

        for (Room r : rooms) {
            if (!r.isBooked) {
                r.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Rooms Available.");
        }
    }

    
    public void bookRoom(int roomNumber) {

        for (Room r : rooms) {

            if (r.roomNumber == roomNumber) {

                if (!r.isBooked) {
                    r.isBooked = true;
                    System.out.println("Room Booked Successfully.");
                } else {
                    System.out.println("Room Already Booked.");
                }

                return;
            }
        }

        System.out.println("Room Not Found.");
    }

   
    public void checkOutRoom(int roomNumber) {

        for (Room r : rooms) {

            if (r.roomNumber == roomNumber) {

                if (r.isBooked) {
                    r.isBooked = false;
                    System.out.println("Check-Out Successful.");
                } else {
                    System.out.println("Room is already Available.");
                }

                return;
            }
        }

        System.out.println("Room Not Found.");
    }

   
    public void searchRoom(int roomNumber) {

        for (Room r : rooms) {

            if (r.roomNumber == roomNumber) {
                r.displayRoom();
                return;
            }
        }

        System.out.println("Room Not Found.");
    }

    
    public void countAvailableRooms() {

        int count = 0;

        for (Room r : rooms) {
            if (!r.isBooked) {
                count++;
            }
        }

        System.out.println("Available Rooms : " + count);
    }
}