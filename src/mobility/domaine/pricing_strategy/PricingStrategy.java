package mobility.domaine.pricing_strategy;

import mobility.domaine.Rental;

public interface PricingStrategy { //interface au lieu de class pour définir un contrat de tarification sans imposer de données ni d'héritage
    
    double calculCost(Rental rental);
       
}