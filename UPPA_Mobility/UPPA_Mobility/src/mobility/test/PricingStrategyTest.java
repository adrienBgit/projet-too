package mobility.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import mobility.Bike;
import mobility.FlatRatePricingStrategy;
import mobility.MobilityService;
import mobility.PerMinutePricingStrategy;
import mobility.PricingStrategy;
import mobility.Rental;
import mobility.Station;
import mobility.User;

public class PricingStrategyTest {
    @Test
    void testSameRental() {
        User alice = new User("U-1", "Alice");
        Station campusNord = new Station("CampusNord", 5);
        Bike b104 = new Bike("B-104", true);
        campusNord.addBike(b104);

        LocalDateTime start = LocalDateTime.of(2026, 5, 1, 10, 0);
        MobilityService service = new MobilityService();
        Rental rental = service.rentBike(alice, b104, campusNord, start);
        rental.finish(start.plusMinutes(10));

        PricingStrategy flatRate = new FlatRatePricingStrategy();
        PricingStrategy perMinute = new PerMinutePricingStrategy();

        assertEquals(0, new BigDecimal("2.00").compareTo(flatRate.calculCost(rental)));
        assertEquals(0, new BigDecimal("0.50").compareTo(perMinute.calculCost(rental)));

        assertFalse(rental.isActive());
        assertEquals(start, rental.getStartTime());
        assertEquals(start.plusMinutes(10), rental.getReturnTime());
    }

    @Test
    void testFlatRateLocationNull() {
        PricingStrategy flatRate = new FlatRatePricingStrategy();
        assertThrows(IllegalStateException.class, () -> flatRate.calculCost(null));
    }

    @Test
    void testFlatRateLocationActive() {
        PricingStrategy flatRate = new FlatRatePricingStrategy();

        User alice = new User("U-1", "Alice");
        Station campusNord = new Station("CampusNord", 5);
        Bike b104 = new Bike("B-104", true);
        campusNord.addBike(b104);

        Rental activeRental = new MobilityService().rentBike(
                alice, b104, campusNord, LocalDateTime.of(2026, 5, 1, 10, 0));

        assertThrows(IllegalStateException.class, () -> flatRate.calculCost(activeRental));
    }
}
