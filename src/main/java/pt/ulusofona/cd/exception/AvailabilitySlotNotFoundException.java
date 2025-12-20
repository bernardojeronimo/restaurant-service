package pt.ulusofona.cd.exception;

public class AvailabilitySlotNotFoundException extends RuntimeException {
    public AvailabilitySlotNotFoundException(String message) {
        super(message);
    }
}