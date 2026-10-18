package org.nailyourinterview.lld.parking_lot;

public class Ticket {
    private final Vehicle vehicle;
    private final Slot slot;
    private final int slotNumber;
    private final long entryTime;

    public Ticket(Vehicle vehicle, Slot slot, int slotNumber) {
        this.vehicle = vehicle;
        this.slot = slot;
        this.slotNumber = slotNumber;
        this.entryTime = System.currentTimeMillis();
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Slot getSlot() {
        return slot;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public long getEntryTime() {
        return entryTime;
    }
}