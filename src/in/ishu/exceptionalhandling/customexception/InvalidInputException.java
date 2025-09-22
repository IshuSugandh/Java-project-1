package in.ishu.exceptionalhandling.customexception;

public class InvalidInputException extends RuntimeException{
    
    public InvalidInputException(String message) {
        super(message);
    }
}
