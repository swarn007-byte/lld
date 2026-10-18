package org.nailyourinterview.lld.parking_lot;

public class Slot {
    private final int slotNumber;
    private Vehicle vehicle;
    private boolean available;

    public Slot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.vehicle = null;
        this.available = true;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isAvailable() {
        return available;
    }

    public void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.available = false;
    }

    public void unpark() {
        this.vehicle = null;
        this.available = true;
    }
}