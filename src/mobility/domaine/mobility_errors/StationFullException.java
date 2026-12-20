package mobility.domaine.mobility_errors;

public class StationFullException extends RentalRejectedException {
    public StationFullException(String message){
        super(message);

    }
    
}