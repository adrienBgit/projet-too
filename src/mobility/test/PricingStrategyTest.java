package mobility.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mobility.application.MobilityService;
import mobility.domaine.Bike;
import mobility.domaine.Rental;
import mobility.domaine.Station;
import mobility.domaine.User;
import mobility.domaine.pricing_strategy.FlatRatePricingStrategy;
import mobility.domaine.pricing_strategy.PerMinutePricingStrategy;
import mobility.domaine.pricing_strategy.PricingStrategy;

public class PricingStrategyTest {

    private PricingStrategy flatRate;
    private PricingStrategy perMinute;
    private User alice;
    private Station campusNord;
    private Bike b104;
    private LocalDateTime start;
    private MobilityService service;
    private Rental rental;

    @BeforeEach void setup() {
        flatRate = new FlatRatePricingStrategy();
        perMinute = new PerMinutePricingStrategy();
        alice = new User("U-1", "Alice");
        campusNord = new Station("CampusNord", 5);
        b104 = new Bike("B-104", true);
        campusNord.addBike(b104);
        start = LocalDateTime.of(2026, 5, 1, 10, 0);
        service = new MobilityService();
        rental = service.rentBike(alice, b104, campusNord, start);
    }
    @Test
    void testSameRental() {

        rental.finish(start.plusMinutes(10));

        assertEquals(0.5, perMinute.calculCost(rental),1e-9);
        assertEquals(2.0, flatRate.calculCost(rental),1e-9);

        assertFalse(rental.isActive());
        assertEquals(start, rental.getStartTime());
        assertEquals(start.plusMinutes(10), rental.getReturnTime());
    }

    @Test
    void testFlatRateLocationNull() {
        assertThrows(IllegalStateException.class, () -> flatRate.calculCost(null));
    }
    @Test
    void testPerMinuteLocationNull() {
        assertThrows(IllegalStateException.class, () -> perMinute.calculCost(null));
    }

    @Test
    void testFlatRateLocationActive() {
        assertThrows(IllegalStateException.class, () -> flatRate.calculCost(rental));
    }
    @Test
    void testPerMinuteLocationActive() {
        assertThrows(IllegalStateException.class, () -> perMinute.calculCost(rental));
    }

    @Test
    void testFinLocMoins1Min() {
        rental.finish(start.plusSeconds(30));
        assertEquals(0.0, perMinute.calculCost(rental),1e-9);
        assertEquals(2.0, flatRate.calculCost(rental),1e-9);
        assertFalse(rental.isActive());
    }
    //faire peut etre plus de test
}