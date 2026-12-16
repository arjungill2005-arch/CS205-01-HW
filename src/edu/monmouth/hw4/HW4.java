package edu.monmouth.hw4;

import edu.monmouth.hw3.HW3Constants;
import edu.monmouth.vehicle.*;
import java.io.*;
import java.util.*;

public class HW4 {
    public static Properties initializeProperties(String fileName) {
        Properties properties = new Properties();
        FileInputStream input = null;
        // read the file line by line
        try {
            input = new FileInputStream(fileName);
            properties.load(input);

            properties.list(System.out);
            if (properties.getProperty("LogFileName") == null) {
                System.err.println("Missing LogFileName property in properties file");
                System.exit(HW4Constants.MISSING_PROPERTY);
            }
            if (properties.getProperty("DataFileName") == null) {
                System.err.println("Missing DataFileName property in properties file");
                System.exit(HW4Constants.MISSING_PROPERTY);
            }
            if (properties.getProperty("Delimiter") == null) {
                System.err.println("Missing Delimiter property in properties file");
                System.exit(HW4Constants.MISSING_PROPERTY);
            }
            if (properties.getProperty("Stage") == null) {
                System.err.println("Missing Stage property in properties file");
                System.exit(HW4Constants.MISSING_PROPERTY);
            }

        } catch (FileNotFoundException ioe) {
            System.err.println("Cannot open Strings file " + ioe.getMessage());
            ioe.printStackTrace();
            System.exit(HW4Constants.INVALID_PROPERTIES_FILE);
        } catch (IOException e) {
            System.err.println("Failed to load the properties file " + e.getMessage());
            e.printStackTrace();
            System.exit(HW4Constants.FAILED_TO_LOAD_PROPERTIES_FILE);
        } finally {
            // close sc only if it succeeded to open
            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                    e.printStackTrace();
                    System.exit(HW4Constants.FAILED_TO_CLOSE_PROPERTIES_FILE);
                }
            }

        }
        return properties;

    }
    public static void redirectStdOutStdErr(String fileName) {
        // redirect STDOUT & STDERR to file name given in args[0]
        try {
            PrintStream redirectStream = new PrintStream(fileName);
            System.setOut(redirectStream);
            System.setErr(redirectStream);
        } catch(FileNotFoundException ioe) {
            System.err.println("Cannot redirect stderr and stdout " + ioe.getMessage());
            ioe.printStackTrace();
            System.exit(HW4Constants.FAILED_REDIRECT);
        }
    }

    private static void verifyEquals() {
        try {
            Boat boat1 = new Boat(PowerTypes.GASOLINE, 200);
            Boat boat2 = new Boat(PowerTypes.GASOLINE, 110);
            Boat boat3 = new Boat(PowerTypes.GASOLINE, 110);
            Boat boat4 = new Boat(PowerTypes.DEISEL, 200);


            Car car1 = new Car(PowerTypes.GASOLINE, 100);
            Car car2 = new Car(PowerTypes.GASOLINE, 50);
            Car car3 = new Car(PowerTypes.GASOLINE, 50);
            Car car4 = new Car(PowerTypes.DEISEL, 100);

            Plane plane1 = new Plane(PowerTypes.GASOLINE);
            Plane plane2 = new Plane(PowerTypes.GASOLINE);
            Plane plane3 = new Plane(PowerTypes.DEISEL);

            // Verify the equals() method
            // Boat Checks
            if (boat1.equals(boat2)) {
                throw new Exception("Failed boat equals");
            }
            if (!boat2.equals(boat3)) {
                throw new Exception("Failed boat equals");
            }
            if (boat1.equals(boat4)) {
                throw new Exception("Failed boat equals");
            }

            // Car checks
            if (car1.equals(car2)) {
                throw new Exception("Failed car equals");
            }
            if (!car2.equals(car3)) {
                throw new Exception("Failed car equals");
            }
            if (car1.equals(car4)) {
                throw new Exception("Failed car equals");
            }

            // Plane checks
            if (!plane1.equals(plane2)) {
                throw new Exception("Failed plane equals");
            }
            if (plane2.equals(plane3)) {
                throw new Exception("Failed plane equals");
            }

            System.out.println("Verified equals method on Boat, Car, Plane classes");
        } catch (BoatException | CarException e) {
            System.err.println(e.getMessage());
            System.exit(HW4Constants.FAILED_VERIFICATION);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
            System.exit(HW4Constants.FAILED_EQUALITY);
        }
    }

    public static void verifyCompareTo() {

        try {
            Boat boat1 = new Boat(PowerTypes.GASOLINE, 200);
            Boat boat2 = new Boat(PowerTypes.GASOLINE, 110);
            Boat boat3 = new Boat(PowerTypes.GASOLINE, 110);
            Boat boat4 = new Boat(PowerTypes.DEISEL, 200);


            Car car1 = new Car(PowerTypes.GASOLINE, 100);
            Car car2 = new Car(PowerTypes.GASOLINE, 50);
            Car car3 = new Car(PowerTypes.GASOLINE, 50);
            Car car4 = new Car(PowerTypes.DEISEL, 100);

            Plane plane1 = new Plane(PowerTypes.GASOLINE);
            Plane plane2 = new Plane(PowerTypes.GASOLINE);
            Plane plane3 = new Plane(PowerTypes.DEISEL);

            // Verify the compareTo() method
            // Boat Checks
            if (boat1.compareTo(boat2) <= 0) {
                throw new Exception("Failed boat comparison");
            }
            if (boat2.compareTo(boat3) != 0) {
                throw new Exception("Failed boat comparison");
            }
            if (boat1.compareTo(boat4) >= 0) {
                throw new Exception("Failed boat comparison");
            }

            // Car checks
            if (car1.compareTo(car2) <= 0) {
                throw new Exception("Failed car comparison");
            }
            if (car2.compareTo(car3) != 0) {
                throw new Exception("Failed car comparison");
            }
            if (car1.compareTo(car4) >= 0) {
                throw new Exception("Failed car comparison");
            }

            // Plane checks
            if (plane1.compareTo(plane2) != 0) {
                throw new Exception("Failed plane comparison");
            }
            if (plane2.compareTo(plane3) >= 0) {
                throw new Exception("Failed plane comparison");
            }

            System.out.println("Verified compareTo method on Boat, Car, Plane classes");
        } catch (BoatException | CarException e) {
            System.err.println(e.getMessage());
            System.exit(HW4Constants.FAILED_VERIFICATION);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
            System.exit(HW4Constants.FAILED_COMPARE_TO);
        }
    }

    public static void verifyHashCode() {

        try {
            Boat boat1 = new Boat(PowerTypes.GASOLINE, 200);
            Boat boat2 = new Boat(PowerTypes.GASOLINE, 110);
            Boat boat3 = new Boat(PowerTypes.GASOLINE, 110);
            Boat boat4 = new Boat(PowerTypes.DEISEL, 200);


            Car car1 = new Car(PowerTypes.GASOLINE, 100);
            Car car2 = new Car(PowerTypes.GASOLINE, 50);
            Car car3 = new Car(PowerTypes.GASOLINE, 50);
            Car car4 = new Car(PowerTypes.DEISEL, 100);

            Plane plane1 = new Plane(PowerTypes.GASOLINE);
            Plane plane2 = new Plane(PowerTypes.GASOLINE);
            Plane plane3 = new Plane(PowerTypes.DEISEL);

            // Verify the hashcode() method
            // Boat Checks
            if (boat1.hashCode() == boat2.hashCode()) {
                throw new Exception("Failed boat hashcode");
            }
            if (boat2.hashCode() != boat3.hashCode()) {
                throw new Exception("Failed boat hashcode");
            }
            if (boat1.hashCode()  == boat4.hashCode()) {
                throw new Exception("Failed boat hashcode");
            }

            // Car checks
            if (car1.hashCode() == car2.hashCode()) {
                throw new Exception("Failed car hashcode");
            }
            if (car2.hashCode() != car3.hashCode()) {
                throw new Exception("Failed car hashcode");
            }
            if (car1.hashCode() == car4.hashCode()) {
                throw new Exception("Failed car hashcode");
            }

            // Plane checks
            if (plane1.hashCode() != plane2.hashCode()) {
                throw new Exception("Failed plane hashcode");
            }
            if (plane2.hashCode() == plane3.hashCode()) {
                throw new Exception("Failed plane hashcode");
            }

            System.out.println("Verified hashcode method on Boat, Car, Plane classes");
        } catch (BoatException | CarException e) {
            System.err.println(e.getMessage());
            System.exit(HW4Constants.FAILED_VERIFICATION);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
            System.exit(HW4Constants.FAILED_HASHCODE);
        }
    }

    public static void loadDataFile(String fileName, String delimiter, Set<Boat> boats, Set<Car> cars, Set<Plane> planes) {
        /*
        - Open and read the data file.
        - Parse each line, using the separator as specified in the Delimiter property. When provided the
        proper data, create an object from each line’s components. Assure proper exception handling.
        - Populate the appropriate TreeSet with objects created from the data file
         */

        File file = new File(fileName);
        Scanner sc = null;
        try {
            sc = new Scanner(file);

            while(sc.hasNextLine()) {
                try {
                    String line = sc.nextLine();
                    // split by the key value delimiter (":")
                    String[] parts = line.split(delimiter);
                    // validate the length of parts is at least 2
                    if(parts.length < 2) {
                        System.err.println("Invalid vehicle parts count: " + line);
                        continue;
                    }

                    String vehicleType = parts[0]; // should be 'b' or 'c' or 'p', but it could be something else that is invalid
                    String powerSource = parts[1];
                    // validating powerSource token
                    PowerTypes pt = PowerTypes.valueOf(powerSource); // throws IllegalArgumentException when invalid

                    if (vehicleType.equals("c")) {
                        // handle car case
                        if (parts.length != 3) {
                            System.err.println("Car needs three parts but the given amount is " + parts.length);
                            continue;
                        }
                        // validating the engineSize
                        int engineSize  = Integer.parseInt(parts[2]);
                        Car c = new Car(pt, engineSize);
                        cars.add(c);
                    }
                    else if (vehicleType.equals("b")) {
                        // handle boat case
                        if (parts.length != 3) {
                            System.err.println("Boat needs three parts but the given amount is " + parts.length);
                            continue;
                        }
                        int boatLength = Integer.parseInt(parts[2]);
                        Boat b = new Boat(pt, boatLength);
                        boats.add(b);

                    } else if (vehicleType.equals("p")) { // My New Class
                        // handle plane case
                        if (parts.length != 2) {
                            System.err.println("Plane needs two parts but the given amount is " + parts.length);
                            continue;
                        }
                        Plane p = new Plane(pt);
                        planes.add(p);
                    } else {
                        // invalid vehicle symbol, send message to serr and exit
                        System.err.println("Invalid Vehicle symbol " + vehicleType);
                    }

                } catch (IllegalArgumentException | BoatException | CarException e) {
                    // record message to serr and continue (not exit)
                    System.err.println(e.getMessage());
                }
            }

        } catch (FileNotFoundException ioe) {
            System.err.println("Cannot open Strings file " + ioe.getMessage());
            ioe.printStackTrace();
            System.exit(HW3Constants.INVALID_DATA_FILE);
        } finally {
            // close sc only if it succeeded to open
            if (sc != null) {
                sc.close();
            }
        }
    }

    public static void main(String[] args) {

        if (args.length != HW4Constants.EXPECTED_ARGS_COUNT) {
            System.err.println(HW4Constants.EXPECTED_ARGS_COUNT + " command arguments must be given");
            System.exit(HW4Constants.INVALID_ARGUMENTS_COUNT);
        }
        // The first command line argument (args[0]) specifies the name of a properties file
        String propertiesFileName = args[0];
        Properties properties = initializeProperties(propertiesFileName);
        if (!properties.getProperty("Stage").equals("development")) {
            redirectStdOutStdErr(properties.getProperty("LogFileName"));
        }

        verifyEquals();
        verifyCompareTo();
        verifyHashCode();

        String dataFileName = properties.getProperty("DataFileName");
        String delimiter = properties.getProperty("Delimiter");

        Set<Boat> boats = new TreeSet<>();
        Set<Car> cars = new TreeSet<>();
        Set<Plane> planes = new TreeSet<>();


        // load data
        loadDataFile(dataFileName, delimiter, boats, cars, planes);

        System.out.println(boats);
        System.out.println(cars);
        System.out.println(planes);

        // Car
        Set<Car> treeCarEngineSize = new TreeSet<>(new CarEngineSize());
        treeCarEngineSize.addAll(cars);
        System.out.println(treeCarEngineSize);

        // Boat
        Set<Boat> treeBoatLength=new TreeSet<>(new BoatLength());
        treeBoatLength.addAll(boats);
        System.out.println(treeBoatLength);

        // Plane
        Set<Plane> treePlanePowerSource = new TreeSet<>(new PlanePowerSource());
        treePlanePowerSource.addAll(planes);
        System.out.println(treePlanePowerSource);

        System.out.println("Assignment 4 - In Class Part 2:");
        Queue<Boat> boatQueue = new PriorityQueue<>(boats);
        System.out.println("PriorityQueue contents: " + boatQueue);

        try {
            Boat boatInQueue = new Boat(PowerTypes.GASOLINE, 100);
            Boat boatNotInQueue = new Boat(PowerTypes.GASOLINE, 110);

            System.out.println("Queue contains " + boatInQueue + ": " + boatQueue.contains(boatInQueue));
            System.out.println("Queue contains " + boatNotInQueue + ": " + boatQueue.contains(boatNotInQueue));
        } catch (BoatException e) {
            System.err.println(e.getMessage());
            System.exit(HW4Constants.FAILED_VERIFICATION);
        }

        // 8
        while (!boatQueue.isEmpty()) {
            System.out.println("Polled: " + boatQueue.poll());
        }

    }

}
