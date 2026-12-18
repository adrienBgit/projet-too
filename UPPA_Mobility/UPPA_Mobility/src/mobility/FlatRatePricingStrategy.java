package mobility;

import java.math.BigDecimal;
import mobility.Rental;
import mobility.PricingStrategy;

public class FlatRatePricingStrategy implements PricingStrategy{
    private static final BigDecimal FLAT_RATE = new BigDecimal("2.00");
    
    @Override
    public BigDecimal calculCost(Rental rental){
        if(rental == null || rental.isActive()){
            throw new IllegalStateException("Location non terminée");
        }
        return FLAT_RATE;
    }
}
