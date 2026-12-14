package edu.monmouth.hw4;

import edu.monmouth.vehicle.Boat;

import java.util.Comparator;

public class BoatLength implements Comparator<Boat> {

    @Override
    public int compare(Boat boat1, Boat boat2) {
        return boat2.getBoatLength() - boat1.getBoatLength();
    }
}
