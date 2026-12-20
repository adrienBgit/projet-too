package mobility.observer;
import mobility.domaine.Rental;

public class RentalAffichageObserver implements RentalObserver {
    @Override
    public void onRentalStarted(Rental rental){
        String message = "[AFFICHAGE] - [EMPRUNT REUSSI] : " + rental.getUser().getName() + " a emprunte le velo " + rental.getBike().getId();
        System.out.println(message);
    }

    @Override
    public void onRentalFinished(Rental rental){
        String message = "[AFFICHAGE] - [RETOUR REUSSI] : " + rental.getUser().getName() + " a restitue le velo " + rental.getBike().getId();
        System.out.println(message);
    }
}