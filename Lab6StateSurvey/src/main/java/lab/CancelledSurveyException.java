package lab;

public class CancelledSurveyException extends Exception {
    public CancelledSurveyException() {
        super("Your survey has been cancelled.");
    }
}
