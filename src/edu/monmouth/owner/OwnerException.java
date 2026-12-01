package edu.monmouth.owner;

public class OwnerException extends Exception {
    public OwnerException() {
        super("Generic owner exception");
    }
    public OwnerException(String message) {
        super(message);
    }

}
