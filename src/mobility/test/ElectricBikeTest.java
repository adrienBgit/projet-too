package mobility.test;

import org.junit.jupiter.api.Test;

import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;

import static org.junit.jupiter.api.Assertions.*;

// Faire un test
//Source Action -> generate-test -> Junit5 -> ta méthode
public class ElectricBikeTest {
    @Test
    void testCanBeRented() {
        //test si un vélo électrique peut être Louer quand il a un niveau de batterie égal à 10% (la limite avant une batterie trop basse)
        Bike bike = new ElectricBike("Eb-201", 10);
        assertTrue(bike.canBeRented());
        //test si un vélo électrique peut être Louer quand il a un niveau de batterie égal à 5% (la batterie est trop basse)
        bike = new ElectricBike("Eb-201", 5);
        assertFalse(bike.canBeRented());
        //test si un vélo électrique peut être Louer quand il a un niveau de batterie égal à 50% (la batterie est assez chargée)
        bike = new ElectricBike("Eb-201", 50);
        assertTrue(bike.canBeRented());
    }

    @Test
    //test si un vélo électrique peut avoir un niveau de batterie négatif
    void testNivBatterieNegatif() {
    assertThrows(IllegalArgumentException.class,
    () -> new ElectricBike("EB-NEG", -1));
    }

    @Test
    //test si un vélo électrique peut avoir un niveau de batterie supérieur à 100
    void testNivBatterieSup100() {
    assertThrows(IllegalArgumentException.class,
    () -> new ElectricBike("EB-SUP100", 101));
    }
}