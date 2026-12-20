package mobility.application;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import mobility.domaine.mobility_errors.RentalProcessingException;
import mobility.domaine.mobility_errors.RentalRejectedException;
import mobility.domaine.mobility_errors.StationFullException;
import mobility.observer.RentalObserver;
import mobility.domaine.Bike;
import mobility.domaine.Rental;
import mobility.domaine.Station;
import mobility.domaine.User;
import mobility.infrastructure.logging.EventLogger;
import mobility.infrastructure.logging.FileEventLogger;
import java.io.IOException;


public class MobilityService{
    private List<Rental> ListeRentals;
    private final EventLogger logger;
    private final List<RentalObserver> ListeObserver;

    //Constructeurs 
    public MobilityService(EventLogger logger){
        this.logger = logger;
        this.ListeRentals = new ArrayList<>();
        this.ListeObserver = new ArrayList<>();
    }

    public MobilityService(){
        this(new FileEventLogger(java.nio.file.Path.of("mobility.log")));
    }

    //Méthodes

    //Emprunte un vélo dans sa station et enregistre l'heure de l'emprunt
    public Rental rentBike(User user, Bike bike, Station station, LocalDateTime startTime){
        if(user == null || bike == null || station == null || startTime == null){
            try{
                logger.logError("- Parametre nul");
            }catch(IOException e){
                System.out.println("Erreur parametre nul" + e.getMessage());
            }
            throw new IllegalArgumentException("Tous les paramètres doivent être fournis");
        }
        if(!bike.canBeRented()){
            try{
                logger.logError("- Le vélo " + bike.getId() + " est indisponible");
            }catch(IOException e){
                System.out.println("Erreur" + e.getMessage());
            }
            throw new RentalRejectedException("Bike cannot be rented");
        }
        if(!station.containsBike(bike)){
            try{
                logger.logError("- Le vélo " + bike.getId() + " n'est pas dans la station");
            }catch(IOException e){
                System.out.println("Erreur" + e.getMessage());
            }
            throw new IllegalArgumentException("Bike does not belong to this station");
        }
        for(Rental r : this.ListeRentals) {
            if(r.isActive() && r.getBike() == bike) {
                try {
                    logger.logError("- Le vélo " + bike.getId() + " est déjà loué");
                }catch (IOException e) {

                    System.err.println("Erreur" + e.getMessage());
                }
                throw new RentalRejectedException("Le vélo à déjà une location active");
            }
        }

        try {
            station.removeBike(bike);
             bike.setAvailable(false);
        }
        catch (RuntimeException re) {
            if(!station.containsBike(bike)) {
                station.addBike(bike);
            }
            bike.setAvailable(true);
            try {
                logger.logError("- Erreur technique lors de la location du vélo " + bike.getId());
            } 
            catch (IOException e) {
             System.err.println("Erreur log : " + e.getMessage());
            }
            throw new RentalProcessingException("Erreur technique lors de la location", re);
        }

        Rental rental = new Rental(user, bike, startTime);
        this.ListeRentals.add(rental);
         try{
            logger.logInfo("- Emprunt accepté: " + bike.getId());
        }catch(IOException e){
            System.out.println("Erreur" + e.getMessage());
        }
        NotifRentalSuccess(rental);
        return rental;
    }

    //Rends un vélo dans une station et enregistre l'heure de retour
    public void returnBike(Rental rental, Station station, LocalDateTime returnTime){
        
        if(rental == null || station == null || returnTime == null){
            try{
                logger.logError("- Retour refusé : Parametre nul");
            }catch(IOException e){
                System.out.println("Erreur retour velo" + e.getMessage());
            }
            throw new IllegalArgumentException("Parametres invalides"); 
        }
        if(!rental.isActive()){
            try{
                logger.logError("- Le vélo " + rental.getBike().getId() + " est inactif ");
            }catch(IOException e){
                System.out.println("Erreur" + e.getMessage());
            }
            throw new IllegalStateException("Location pas active");
        }
        if(station.isFull()){
            try{
                logger.logError("- La station d'arrivée est déjà pleine");
            }catch(IOException e){
                System.out.println("Erreur" + e.getMessage());
            }
            throw new StationFullException("La station d'arrivée est déjà pleine");
        }
        if(returnTime.isBefore(rental.getStartTime())){
            try{
                logger.logError("- L'heure de retour précède l'heure d'arrivée");
            }catch(IOException e){
                System.out.println("Erreur" + e.getMessage());
            }
            throw new IllegalArgumentException("L'heure de retour ne peut pas être antérieure à l'heure de début");
        }

        rental.finish(returnTime);
        station.addBike(rental.getBike());
        rental.getBike().setAvailable(true);
        try{
            logger.logInfo("- Retour accepté : " + rental.getBike().getId());
        }catch(IOException e){
            System.out.println("Erreur" + e.getMessage());
        }
        NotifReturnSuccess(rental);
    }

    // Méthode Observer

    public void addObserver(RentalObserver observer){
        this.ListeObserver.add(observer);
    }

    public void removeObserver(RentalObserver observer){
        this.ListeObserver.remove(observer);
    }

    public void NotifRentalSuccess(Rental rental){
        for(RentalObserver observer : this.ListeObserver) {
            try{
                observer.onRentalStarted(rental);
            }catch(Exception e){
                System.out.println("Erreur dans d'un des observateurs" + e.getMessage());
            }
        }
    }

    public void NotifReturnSuccess(Rental rental){
        for(RentalObserver observer : this.ListeObserver) {
            try{
                observer.onRentalFinished(rental);
            }catch(Exception e){
                System.out.println("Erreur dans un des observateurs" + e.getMessage());
            }
        }
    }

}