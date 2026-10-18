package org.nailyourinterview.lld.parking_lot;

public class TicketGenerator {
    private static int ticketCounter = 0;

    public Ticket generateTicket(Vehicle vehicle, int slotNumber) {
        return new Ticket(vehicle, null, slotNumber);
    }
}