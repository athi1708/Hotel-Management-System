public class Room {
    int roomNumber;
    String roomType;
    double pricePerDay;
    boolean isBooked;
    public Room(int roomNumber,String roomType,double pricePerDay){
        this.roomNumber=roomNumber;
        this.roomType=roomType;
        this.pricePerDay=pricePerDay;
        this.isBooked=false;
    }
    public void displayRoom(){
        System.out.println("Room Number : "+roomNumber);
        System.out.println("Room Type   : "+roomType);
        System.out.println("Price/Day   : "+pricePerDay);
        System.out.println("Status      : "+(isBooked?"Booked":"Available"));
    }
}