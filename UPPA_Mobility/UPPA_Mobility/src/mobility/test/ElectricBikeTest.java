package mobility.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import mobility.Bike.java;
import mobility.ElectricBike;

class ElectricBikeTest {
    
    @Test
    void batteryAtThresholdAllowsRental() {
        Bike bike = new EllectricBike("EB-201",10);
        assertTrue(bike.canBeRented());
    }
}