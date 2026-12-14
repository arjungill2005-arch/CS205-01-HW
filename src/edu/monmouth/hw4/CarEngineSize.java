package edu.monmouth.hw4;

import edu.monmouth.vehicle.Car;

import java.util.Comparator;

public class CarEngineSize implements Comparator<Car> {

    @Override
    public int compare(Car car1, Car car2) {
        // when the return number is negative it will order car1 ahead of car2
        // when the return number is positive it will order car2 ahead of car1
        return car2.getEngineSize() - car1.getEngineSize();
    }

}
