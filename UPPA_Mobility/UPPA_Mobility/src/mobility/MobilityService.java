package mobility;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import mobility.mobility_errors.RentalProcessingException;
import mobility.mobility_errors.RentalRejectedException;
import mobility.mobility_errors.StationFullException;

public class MobilityService{
    private List<Rental> ListeRentals = new ArrayList<>();
    //Méthodes

    //Emprunte un vélo dans sa station et enregistre l'heure de l'emprunt
    public Rental rentBike(User user, Bike bike, Station station, LocalDateTime startTime){
        if(user == null || bike == null || station == null || startTime == null){
            throw new IllegalArgumentException("Tous les paramètres doivent être fournis");
        }
        if(!bike.canBeRented()){
            throw new RentalRejectedException("Bike cannot be rented");
        }
        if(!station.containsBike(bike)){
            throw new IllegalArgumentException("Bike does not belong to this station");
        }
        for(Rental r : ListeRentals) {
            if(r.isActive() && r.getBike() == bike) {
                throw new RentalRejectedException("Le vélo à déjà une location active");
            }
        }

        try {
            station.removeBike(bike);
             bike.setAvailable(false);
        }
        catch (RuntimeException e) {
            if(!station.containsBike(bike)) {
                station.addBike(bike);
            }
            bike.setAvailable(true);
            throw new RentalProcessingException("Erreur technique lors de la location", e);
        }

        Rental rental = new Rental(user, bike, startTime);
        ListeRentals.add(rental);
        return rental;
    }

    //Rends un vélo dans une station et enregistre l'heure de retour
    public void returnBike(Rental rental, Station station, LocalDateTime returnTime){
        
        if(rental == null || station == null || returnTime == null){
            throw new IllegalArgumentException("Parametres invalides"); 
        }
        if(!rental.isActive()){
            throw new IllegalStateException("Location pas active");
        }
        if(station.isFull()){
            throw new StationFullException("La station d'arrivée est déjà pleine");
        }
        if(returnTime.isBefore(rental.getStartTime())){
            throw new IllegalArgumentException("L'heure de retour ne peut pas être antérieure à l'heure de début");
        }

        rental.finish(returnTime);
        station.addBike(rental.getBike());
        rental.getBike().setAvailable(true);
    }
}