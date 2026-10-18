package org.nailyourinterview.lld.parking_lot;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(5);

        Vehicle car1 = new Vehicle("ABC123", "Red");
        Vehicle car2 = new Vehicle("XYZ789", "Blue");

        Ticket ticket1 = parkingLot.park(car1);
        System.out.println("Car parked: " + ticket1.getSlotNumber());

        Ticket ticket2 = parkingLot.park(car2);
        System.out.println("Car parked: " + ticket2.getSlotNumber());

        System.out.println("Available slots: " + parkingLot.getAvailableSlotsCount());

        boolean removed = parkingLot.unpark(ticket1);
        System.out.println("Car removed: " + removed);

        System.out.println("Available slots after remove: " + parkingLot.getAvailableSlotsCount());
    }
}