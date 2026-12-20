package mobility.domaine.mobility_errors;

public class RentalRejectedException extends IllegalStateException{
    public RentalRejectedException(String message){
        super(message);
        }
}