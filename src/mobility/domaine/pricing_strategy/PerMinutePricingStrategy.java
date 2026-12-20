package mobility.domaine.pricing_strategy;

import java.time.Duration; // Importation de la classe Duration pour calculer la durée entre deux instants

import mobility.domaine.Rental;


public class PerMinutePricingStrategy implements PricingStrategy {
    private final double pricePerMinute = 0.05; // Prix par minute
    
    @Override
    public double calculCost(Rental rental){
         if(rental == null){
            throw new IllegalStateException("Location null");
        }

        if(rental.isActive()){
            throw new IllegalStateException("Location non terminée");
        }
        
        long minutes = Duration.between(rental.getStartTime(), rental.getReturnTime()).toMinutes();

        
        return pricePerMinute * minutes;
    }
}