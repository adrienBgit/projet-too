package mobility;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class BikeTest {
    @Test
    void testCanBeRented() {
        Bike bike = new Bike("Eb-201",true);
        assertTrue(bike.canBeRented());
    }

    
    @Test
    void testSetAvailable() {

    }
}
