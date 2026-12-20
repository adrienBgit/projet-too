package mobility.observer;
import mobility.domaine.Rental;

public class RentalStatsObserver implements RentalObserver {
    private int nbRentalStarted;
    private int nbRentalFinished;

    //Constructeur
    public RentalStatsObserver(){
        this.nbRentalStarted =0;
        this.nbRentalFinished =0;
    }

    //Getter
    public int getNbRentalStarted(){
        return nbRentalStarted;
    }

    public int getNbRentalFinished(){
        return nbRentalFinished;
    }


    // Méthodes
    @Override
    public void onRentalStarted(Rental rental){
        nbRentalStarted++;
    }

    @Override
    public void onRentalFinished(Rental rental){
        nbRentalFinished++;
    }
}