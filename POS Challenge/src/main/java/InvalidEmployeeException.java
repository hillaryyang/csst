public class InvalidEmployeeException extends Exception {
    public InvalidEmployeeException() {
        super("Invalid employee ID. Please enter a valid 4-digit numerical ID.");
    }
}
