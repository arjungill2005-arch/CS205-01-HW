package edu.monmouth.hw3;

public class Properties {

    private String logFileName;
    private String keyValueDelimiter;
    private String delimiterBetweenOwnerAndVehicle;

    public Properties(String logFileName, String keyValueDelimiter, String delimiterBetweenOverAndVehicle){
        this.logFileName = logFileName;
        this.keyValueDelimiter = keyValueDelimiter;
        this.delimiterBetweenOwnerAndVehicle = delimiterBetweenOverAndVehicle;
    }

    public String getKeyValueDelimiter() {
        return keyValueDelimiter;
    }

    public String getLogFileName() {
        return logFileName;
    }

    public String getDelimiterBetweenOwnerAndVehicle() {
        return delimiterBetweenOwnerAndVehicle;
    }

    public void list() {
        System.out.println("LogFileName: " + logFileName);
        System.out.println("KeyValueDelimiter: " + keyValueDelimiter);
        System.out.println("DelimiterBetweenOverAndVehicle: " + delimiterBetweenOwnerAndVehicle);
    }

}
