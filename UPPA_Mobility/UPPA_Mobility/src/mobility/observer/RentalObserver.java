package mobility.observer;

import mobility.Rental;

public interface RentalObserver {
    void onRentalStarted(Rental rental);
    void onRentalFinished(Rental rental);
}