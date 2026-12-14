package edu.monmouth.hw4;

import edu.monmouth.vehicle.Plane;

import java.util.Comparator;

public class PlanePowerSource implements Comparator<Plane> {
    @Override
    public int compare(Plane plane1, Plane plane2) {
        return plane2.powerBy().compareTo(plane1.powerBy());
    }
}
