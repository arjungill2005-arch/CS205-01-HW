package edu.monmouth.vehicle;

public class Plane implements Vehicle, Comparable<Plane> {

    private PowerTypes powerSource;

    public Plane(PowerTypes powerSource) {
        this.setPowerSource(powerSource);
    }

    private void setPowerSource(PowerTypes powerSource) {
        this.powerSource = powerSource;
    }

    public PowerTypes getSetPowerSource() {
        return powerSource;
    }

    @Override
    public void go() {
        System.out.println("Plane takes off");
    }

    @Override
    public void stop() {
        System.out.println("Plane lands");
    }

    @Override
    public PowerTypes powerBy() {
        return powerSource;
    }

    @Override
    public String toString() {
        return "Plane(powerSource=" + powerSource + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        if (!(other instanceof Plane )) {
            return false;
        }

        Plane otherPlane = (Plane) other;
        return this.powerSource == otherPlane.powerSource;
    }

    @Override
    public int hashCode() {
        int result = 31 * powerSource.hashCode();
        return result;
    }


    @Override
    public int compareTo(Plane other) {
        return this.powerSource.compareTo(other.powerSource);
    }
}