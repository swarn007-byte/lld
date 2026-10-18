package org.nailyourinterview.lld.parking_lot;

public class ParkingLot {
    private final int totalSlots;
    private final Slot[] slots;
    private final TicketGenerator ticketGenerator;

    public ParkingLot(int totalSlots) {
        this.totalSlots = totalSlots;
        this.slots = new Slot[totalSlots];
        this.ticketGenerator = new TicketGenerator();
        for (int i = 0; i < totalSlots; i++) {
            slots[i] = new Slot(i + 1);
        }
    }

    public Ticket park(Vehicle vehicle) {
        for (Slot slot : slots) {
            if (slot.isAvailable()) {
                slot.park(vehicle);
                return ticketGenerator.generateTicket(vehicle, slot.getSlotNumber());
            }
        }
        return null;
    }

    public boolean unpark(Ticket ticket) {
        Slot slot = ticket.getSlot();
        if (slot != null && slot.getVehicle().equals(ticket.getVehicle())) {
            slot.unpark();
            return true;
        }
        return false;
    }

    public int getAvailableSlotsCount() {
        int count = 0;
        for (Slot slot : slots) {
            if (slot.isAvailable()) count++;
        }
        return count;
    }
}