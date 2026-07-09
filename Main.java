import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {

            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Room");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Check Out");
            System.out.println("5. Search Room");
            System.out.println("6. Total Available Rooms");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();

                    System.out.print("Enter Room Type (Single/Double/Deluxe): ");
                    String roomType = sc.next();

                    System.out.print("Enter Price Per Day: ");
                    double price = sc.nextDouble();

                    hotel.addRoom(new Room(roomNumber, roomType, price));
                    break;

                case 2:
                    hotel.viewAvailableRooms();
                    break;

                case 3:
                    System.out.print("Enter Room Number to Book: ");
                    int bookRoom = sc.nextInt();
                    hotel.bookRoom(bookRoom);
                    break;

                case 4:
                    System.out.print("Enter Room Number to Check Out: ");
                    int checkOutRoom = sc.nextInt();
                    hotel.checkOutRoom(checkOutRoom);
                    break;

                case 5:
                    System.out.print("Enter Room Number to Search: ");
                    int searchRoom = sc.nextInt();
                    hotel.searchRoom(searchRoom);
                    break;

                case 6:
                    hotel.countAvailableRooms();
                    break;

                case 7:
                    System.out.println("Thank You for Using Hotel Management System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Please try again.");
            }
        }
    }
}