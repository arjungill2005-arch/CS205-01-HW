package edu.monmouth.hw3;

import edu.monmouth.owner.Owner;
import edu.monmouth.owner.OwnerException;
import edu.monmouth.vehicle.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

import java.io.*;
import java.util.*;

public class HW3 {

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
                System.exit(HW3Constants.MISSING_PROPERTY);
            }
            if (properties.getProperty("KeyValueDelimiter") == null) {
                System.err.println("Missing KeyValueDelimiter property in properties file");
                System.exit(HW3Constants.MISSING_PROPERTY);
            }
            if (properties.getProperty("DelimiterBetweenOverAndVehicle") == null) {
                System.err.println("Missing DelimiterBetweenOverAndVehicle property in properties file");
                System.exit(HW3Constants.MISSING_PROPERTY);
            }


        } catch (FileNotFoundException ioe) {
            System.err.println("Cannot open Strings file " + ioe.getMessage());
            ioe.printStackTrace();
            System.exit(HW3Constants.INVALID_PROPERTIES_FILE);
        } catch (IOException e) {
            System.err.println("Failed to load the properties file " + e.getMessage());
            e.printStackTrace();
            System.exit(HW3Constants.FAILED_TO_LOAD_PROPERTIES_FILE);
        } finally {
            // close sc only if it succeeded to open
            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                   System.err.println(e.getMessage());
                   e.printStackTrace();
                   System.exit(HW3Constants.FAILED_TO_CLOSE_PROPERTIES_FILE);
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
            System.exit(HW3Constants.FAILED_REDIRECT);
        }
    }

    public static void verifyAllVehicleTypesEqualsAndHashcode() throws CarException, BoatException {
        Boat boat1 = new Boat(PowerTypes.GASOLINE, 200);
        Boat boat2 = new Boat(PowerTypes.DEISEL, 160);
        Boat boat3 = new Boat(PowerTypes.DEISEL, 160);

        Car car1 = new Car(PowerTypes.ELECTRICITY, 80);
        Car car2 = new Car(PowerTypes.FUELOIL, 65);
        Car car3 = new Car(PowerTypes.FUELOIL, 65);

        Plane plane1 = new Plane(PowerTypes.GASOLINE);
        Plane plane2 = new Plane(PowerTypes.GASOLINE);
        Plane plane3 = new Plane(PowerTypes.DEISEL);


        // boat equality checks (expect true)
        if (!boat2.equals(boat3)) {
            System.err.println("Expected equal boats but failed verification");
            System.exit(HW3Constants.FAILED_EQUALITY);
        }
        if (boat2.hashCode() != boat3.hashCode()) {
            System.err.println("Expected hashcode boats to match but failed verification");
            System.exit(HW3Constants.FAILED_HASHCODE);
        }

        // car checks
        if (!car2.equals(car3)) {
            System.err.println("Expected equal cars but failed verification");
            System.exit(HW3Constants.FAILED_EQUALITY);
        }

        if (car2.hashCode() != car3.hashCode()) {
            System.err.println("Expected hashcode cars to match but failed verification");
            System.exit(HW3Constants.FAILED_HASHCODE);
        }

        // plan checks (expect true)
        if (!plane1.equals(plane2)) {
            System.err.println("Expected equal planes but failed verification");
            System.exit(HW3Constants.FAILED_EQUALITY);
        }

        if (plane1.hashCode() != plane2.hashCode()) {
            System.err.println("Expected hashcode planes to match but failed verification");
            System.exit(HW3Constants.FAILED_HASHCODE);
        }

        // boat equality check (expect false)
        if (boat1.equals(boat2)) {
            System.err.println("Expected not equal boats but failed verification");
            System.exit(HW3Constants.FAILED_EQUALITY);
        }

        if (boat1.hashCode() == boat2.hashCode()) {
            System.err.println("Expected hashcode boats to not match but failed verification");
            System.exit(HW3Constants.FAILED_HASHCODE);
        }
        // car check (expect false)
        if (car1.equals(car2)) {
            System.err.println("Expected not equal cars but failed verification");
            System.exit(HW3Constants.FAILED_EQUALITY);
        }
        if (car1.hashCode() == car2.hashCode()) {
            System.err.println("Expected hashcode cars to not match but failed verification");
            System.exit(HW3Constants.FAILED_HASHCODE);
        }

        // plane check (expect false)
        if(plane1.equals(plane3)) {
            System.err.println("Expected not equal planes but failed verification");
            System.exit(HW3Constants.FAILED_EQUALITY);
        }

        if (plane1.hashCode() == plane3.hashCode()) {
            System.err.println("Expected hashcode planes to not match but failed verification");
            System.exit(HW3Constants.FAILED_HASHCODE);
        }
    }

    public static void loadDataFile(String fileName, Map<Owner, Vehicle> map, Properties properties) {

        File file = new File(fileName);
        Scanner sc = null;
        try {
            sc = new Scanner(file);

            while(sc.hasNextLine()) {
                try {
                    String line = sc.nextLine();
                    // split by the key value delimiter (":")
                    String[] keyValue = line.split(properties.getProperty("KeyValueDelimiter"));
                    // validate the length of keyValue is 2
                    if (keyValue.length != 2) {
                        System.err.println("Invalid data line: " + line);
                        continue;
                    }
                    String ownerStr = keyValue[0];
                    String vehicleStr = keyValue[1];

                    // owner creation
                    String[] ownerParts = ownerStr.split(properties.getProperty("DelimiterBetweenOverAndVehicle")); // e.g. split by ","
                    // validate the length of owner parts is 2
                    if (ownerParts.length != 2) {
                        System.err.println("Invalid owner parts count: " + ownerStr);
                        continue;
                    }
                    // when bad year is given, would catch it in NumberFormatException catch
                    Owner owner = new Owner(ownerParts[0], Integer.parseInt(ownerParts[1]));

                    // vehicle creation
                    String[] vehicleParts = vehicleStr.split(properties.getProperty("DelimiterBetweenOverAndVehicle"));
                    if(vehicleParts.length < 2) {
                        System.err.println("Invalid vehicle parts count: " + vehicleStr);
                        continue;
                    }

                    String vehicleType = vehicleParts[0]; // should be 'b' or 'c', but it could be something else that is invalid
                    String powerSource = vehicleParts[1];
                    // validating powerSource token
                    PowerTypes pt = PowerTypes.valueOf(powerSource); // throws IllegalArgumentException when invalid

                    // create a specific vehicle
                    Vehicle v;

                    if (vehicleType.equals("c")) {
                        // handle car case
                        if (vehicleParts.length != 3) {
                            System.err.println("Car needs three parts but the given amount is " + vehicleParts.length);
                            continue;
                        }
                        // validating the engineSize
                        int engineSize  = Integer.parseInt(vehicleParts[2]);
                        v = new Car(pt, engineSize);
                    }
                    else if (vehicleType.equals("b")) {
                        // handle boat case
                        if (vehicleParts.length != 3) {
                            System.err.println("Boat needs three parts but the given amount is " + vehicleParts.length);
                            continue;
                        }
                        int boatLength = Integer.parseInt(vehicleParts[2]);
                        v = new Boat(pt, boatLength);
                    } else if (vehicleType.equals("p")) { // My New Class
                        // handle plane case
                        if (vehicleParts.length != 2) {
                            System.err.println("Plane needs two parts but the given amount is " + vehicleParts.length);
                            continue;
                        }
                        v = new Plane(pt);
                    } else {
                        // invalid vehicle symbol, send message to serr and exit
                        System.err.println("Invalid Vehicle symbol " + vehicleType);
                        continue;
                    }
                    map.put(owner, v); // add or update the map
                } catch (IllegalArgumentException | OwnerException | BoatException | CarException e) {
                    // record message to serr and continue (not exit)
                    System.err.println(e.getMessage());
                    continue;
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
        // take 2 command line arguments If 2 command line arguments are not present, print a meaningful message to STDERR and exit with
        //a non-zero value.
        Map<Owner, Vehicle> hashMap = null;
        try {
            if (args.length != HW3Constants.EXPECTED_ARGS_COUNT) {
                System.err.println(HW3Constants.EXPECTED_ARGS_COUNT + " command arguments must be given");
                System.exit(HW3Constants.INVALID_ARGUMENTS_COUNT);
            }
            // The first command line argument (args[0]) specifies the name of a properties file
            String propertiesFileName = args[0];
            Properties properties = initializeProperties(propertiesFileName);

            redirectStdOutStdErr(properties.getProperty("LogFileName"));

            verifyAllVehicleTypesEqualsAndHashcode();

            hashMap = new HashMap<>();

            // the second command line argument (args[1]) specifies the name of the data file
            String dataFileName = args[1];

            // call the load data file method
            loadDataFile(dataFileName, hashMap, properties);

            // now the map should be filled
            System.out.println("Map size: " + hashMap.size());

            // print each key and value in the HashMap
            System.out.println("==== All keys and values =====");
            for (Map.Entry<Owner, Vehicle> entry : hashMap.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

            // part 3
            Owner owner = new Owner("Alan Turing", 1912);
            Vehicle vehicle = hashMap.get(owner);
            System.out.println("The Vehicle of Alan Turing: " + vehicle);

            // part 4
            Owner unknownOwner = new Owner("Arjun Gill", 2005);
            boolean doesExist = hashMap.containsKey(unknownOwner);
            System.out.println("Does Arjun Exist: " + doesExist);

            // remove unknownOwner
            Vehicle v = hashMap.remove(unknownOwner);
            System.out.println("After removing Arjun, the vehicle is " + v);
        } catch (OwnerException | CarException | BoatException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }

        System.out.println("Assignment 3 - Part 2:");

        Deque<Owner> ownerStack = new ArrayDeque<>();
        for (Owner currentOwner : hashMap.keySet()) {
            ownerStack.push(currentOwner);
            System.out.println("push " + currentOwner);
        }

        while (true) {
            try {
                Owner currentOwner = ownerStack.pop();
                System.out.println(currentOwner);
            } catch (NoSuchElementException e) {
                System.out.println("All Owners have been popped");
                break;
            }
        }

    }

}
