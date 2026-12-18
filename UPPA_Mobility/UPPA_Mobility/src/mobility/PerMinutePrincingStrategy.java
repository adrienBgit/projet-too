package mobility;

import java.math.BigDecimal;
import java.time.Duration;
import java.math.RoundingMode; // importe l'enm Java pour arrondir BigDecimal 


public class PerMinutePrincingStrategy implements PricingStrategy {
    private static final BigDecimal RATE_PER_MINUTE = new BigDecimal("0.05");
    
    @Override
    public BigDecimal calculCost(Rental rental){
         if(rental == null || rental.isActive()){
            throw new IllegalStateException("Location non terminée");
        }
        
        
        long minutes = Duration.between(rental.getStartTime(), rental.getReturnTime()).toMinutes();
        if (minutes < 0L) { // 0L pour rester sur le meme type que minutes
            throw new IllegalStateException("Durée de location négative");
        }
        
        
        return RATE_PER_MINUTE.multiply(BigDecimal.valueOf(minutes)).setScale(2, RoundingMode.HALF_DOWN);// Formate le montant à 2 décimales(centimes) avec un arrondi classique 
    }
}
