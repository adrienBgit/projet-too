package mobility.observer;

import mobility.domaine.Rental;

public interface RentalObserver {
    void onRentalStarted(Rental rental);
    void onRentalFinished(Rental rental);
}