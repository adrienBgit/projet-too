package mobility.domaine.pricing_strategy;

import mobility.domaine.Rental;

public class FlatRatePricingStrategy implements PricingStrategy{
    private final double PrixBase = 2.0; // Tarif forfaitaire pour la location
    
    @Override
    public double calculCost(Rental rental){
        if(rental == null){
            throw new IllegalStateException("Location null");
        }

        if(rental.isActive()){
            throw new IllegalStateException("Location non terminée");
        }

        return PrixBase;
    }
}