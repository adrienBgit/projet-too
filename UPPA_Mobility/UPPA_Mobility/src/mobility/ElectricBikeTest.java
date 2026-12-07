package mobility;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Faire un test
//Source Action -> generate-test -> Junit5 -> ta méthode
public class ElectricBikeTest {
    @Test
    void testCanBeRented() {
        Bike bike = new ElectricBike("Eb-201", 10);
        assertTrue(bike.canBeRented());
        bike = new ElectricBike("Eb-201", 5);
        assertFalse(bike.canBeRented());
        bike = new ElectricBike("Eb-201", 50);
        assertTrue(bike.canBeRented());
    }

    @Test
    void testNiveauBatterie() {
    assertThrows(IllegalArgumentException.class,
    () -> new ElectricBike("EB-NEG", -1));
}