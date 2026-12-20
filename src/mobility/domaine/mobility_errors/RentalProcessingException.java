package mobility.domaine.mobility_errors;

public class RentalProcessingException extends RuntimeException{
    public RentalProcessingException(String message, Throwable cause){
        super(message, cause);
    }
}    
