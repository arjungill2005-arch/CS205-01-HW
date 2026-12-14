package edu.monmouth.vehicle;

public class Boat implements Vehicle, Comparable<Boat> {

    private int boatLength;
    private PowerTypes powerSource;

    public Boat(PowerTypes powerSource, int boatLength) throws BoatException {
        this.setBoatLength(boatLength);
        this.setPowerSource(powerSource);
    }

    public int getBoatLength() {
        return boatLength;
    }

    public void setBoatLength(int boatLength) throws BoatException {
        if (boatLength < VehicleConstants.MINEBOATLENGTH || boatLength > VehicleConstants.MAXBOATLENGTH) {
            throw new BoatException("Invalid boat length: " + boatLength);
        }
        this.boatLength = boatLength;
    }

    @Override
    public void go() {
        System.out.println("Boat sails");
    }

    @Override
    public void stop() {
        System.out.println("Boat anchors");
    }

    @Override
    public PowerTypes powerBy() {
        return null;
    }

    public PowerTypes getPowerSource() {
        return powerSource;
    }

    public void setPowerSource(PowerTypes powerSource) {
        this.powerSource = powerSource;
    }

    @Override
    public String toString() {
        return "Boat(boatLength=" + boatLength  + ",powerSource=" + powerSource + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        // check other is a Boat type
        if (!(other instanceof Boat)) {
           return false;
        }
        // cast other into Boat object
        Boat otherBoat = (Boat) other;
        return this.powerSource == otherBoat.powerSource && this.boatLength == otherBoat.boatLength;
    }

    @Override
    public int hashCode() {
        int result = 31 * boatLength + powerSource.hashCode();
        return result;
    }

    @Override
    public int compareTo(Boat other) {
        if (this.boatLength > other.boatLength) {
            return 1;
        } else if (this.boatLength < other.boatLength) {
            return -1;
        } else {
           return this.powerSource.compareTo(other.powerSource);
        }
    }
}
