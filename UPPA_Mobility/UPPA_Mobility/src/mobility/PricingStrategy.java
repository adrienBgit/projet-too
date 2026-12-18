package mobility;

import  java.math.BigDecimal; // BigDecimal pour calculé les prix plus facil a utilisé que des real 
import mobility.Rental;

public interface PricingStrategy { //interface au lieu de class pour définir un contrat de tarification sans imposer de données ni d'héritage
    
    BigDecimal calculCost(Rental rental);
       
} 

