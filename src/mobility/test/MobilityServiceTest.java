package mobility.test;

import java.time.LocalDateTime;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mobility.application.MobilityService;
import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Rental;
import mobility.domaine.Station;
import mobility.domaine.User;
import mobility.domaine.mobility_errors.RentalRejectedException;
import mobility.domaine.mobility_errors.StationFullException;
import mobility.observer.RentalAffichageObserver;
import mobility.observer.RentalObserver;
import mobility.observer.RentalStatsObserver;

public class MobilityServiceTest {
    
    // à faire si possible pour réorganiser le code
    /*@BeforeEach
    void setup() {

    }*/
    
    
    
    @Test
    void testRentBike() {
        User alice = new User("U-1", "Alice");
        Station campusNord = new Station("CampusNord", 5);
        Bike b104 = new Bike("B-104", true);
        Bike b105 = new Bike("B-105", true);
        campusNord.addBike(b104);
        campusNord.addBike(b105);
        LocalDateTime start1 = LocalDateTime.now();
        MobilityService service = new MobilityService();
        Rental rental1 = service.rentBike(alice, b104, campusNord, start1);


        // une location active est créée pour Alice et B-104
        assertNotNull(rental1);
        assertTrue(rental1.isActive());
        assertEquals(alice, rental1.getUser());
        assertEquals(b104,rental1.getBike());

        //le vélo n’est plus dans la station de départ
        assertFalse(campusNord.containsBike(b104));

        //le vélo est indisponible
        assertFalse(b104.isAvailable());

        //les autres vélos présents dans la station ne sont pas modifiés.
        assertTrue(b105.isAvailable());
        assertTrue(b105.canBeRented());
    }

    @Test
    void testRentElectricBike() {
        User alice = new User("U-1", "Alice");
        Station campusNord = new Station("CampusNord", 5);
        Bike eb201 = new ElectricBike("EB-201", 50);
        Bike b104 = new Bike("B-104", true);
        campusNord.addBike(eb201);
        campusNord.addBike(b104);
        LocalDateTime start1 = LocalDateTime.now();
        MobilityService service = new MobilityService();
        Rental rental1 = service.rentBike(alice, eb201, campusNord, start1);


        // même test que pour le vélo classique


        // une location active est créée pour Alice et B-104
        assertNotNull(rental1);
        assertTrue(rental1.isActive());
        assertEquals(alice, rental1.getUser());
        assertEquals(eb201, rental1.getBike());

        //le vélo n’est plus dans la station de départ
        assertFalse(campusNord.containsBike(eb201));

        //le vélo est indisponible
        assertFalse(eb201.isAvailable());

        //les autres vélos présents dans la station ne sont pas modifiés.
        assertTrue(b104.isAvailable());
        assertTrue(b104.canBeRented());
    }




    @Test
    void testReturnBike() {
        User alice = new User("U-1", "Alice");
        Station bibliotheque = new Station("bibliothèque", 5);
        Bike eb201 = new ElectricBike("EB-201", 50);
        bibliotheque.addBike(eb201);
       //créer une date à partir de la date actuelle
        LocalDateTime start1 = LocalDateTime.now();
        MobilityService service = new MobilityService();
        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
        //rajouter 1 jour à la date d'emprunt (donc la date de début)
        LocalDateTime end1 = start1.plusDays(1);
        service.returnBike(rental1, bibliotheque, end1);

        //La location n'est plus active
        assertFalse(rental1.isActive());
        assertTrue(bibliotheque.containsBike(eb201));
        assertTrue(eb201.canBeRented());

        //la date de fin correspond à la date fournie
        assertEquals(end1, rental1.getReturnTime());
    }

        /* TEST A METTRE DANS MOBILITY OU ELECTRIC BIKE? */
    @Test
    void testBatterieInsuffisante() {
        User alice = new User("U-1", "Alice");
        Station bibliotheque = new Station("bibliothèque", 5);
        Bike eb201 = new ElectricBike("EB-201", 5);
        bibliotheque.addBike(eb201);
        LocalDateTime start1 = LocalDateTime.now();
        MobilityService service = new MobilityService();
        
        // () -> créer un lambda car on ne veut pas que un rental soit créer
        assertThrows(RentalRejectedException.class, () -> service.rentBike(alice, eb201, bibliotheque, start1));
        assertTrue(bibliotheque.containsBike(eb201));
        assertTrue(eb201.isAvailable());
        assertFalse(eb201.canBeRented());
    }

        @Test
    void test2emeEmpruntMemeElecBike() {
        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");
        Station bibliotheque = new Station("bibliothèque", 5);
        Bike eb201 = new ElectricBike("EB-201", 50);
        bibliotheque.addBike(eb201);
        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime start2 = start1.plusHours(1);
        MobilityService service = new MobilityService();
        
        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
        assertThrows(IllegalStateException.class, () -> service.rentBike(bob, eb201, bibliotheque, start2));

        //demander prof si besoin de plus de test pour la question 4.2
        assertTrue(rental1.isActive());
        assertTrue(rental1.getUser() != bob);


    }

    @Test
    void testReturnStationPleine() {
        User alice = new User("U-1", "Alice");
        Station bibliotheque = new Station("bibliothèque", 1);
        Station campusNord = new Station("CampusNord", 1);
        Bike eb201 = new ElectricBike("EB-201", 50);
        Bike eb202 = new ElectricBike("EB-202", 50);
        bibliotheque.addBike(eb201);
        campusNord.addBike(eb202);
        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime endtime1 = start1.plusDays(3);
        MobilityService service = new MobilityService();

        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
        assertThrows(StationFullException.class, () -> service.returnBike(rental1, campusNord, endtime1));
        assertTrue(campusNord.getListeBike().size() == campusNord.getCapacity());
        
        assertTrue(rental1.isActive());
        assertFalse(eb201.isAvailable());
    }

    @Test
    void testRentBikeLocDejaActive() {
        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");
        Station bibliotheque = new Station("bibliothèque", 1);
        Bike eb201 = new ElectricBike("EB-201", 50);
        bibliotheque.addBike(eb201);
        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime start2 = start1.plusMinutes(5);
        MobilityService service = new MobilityService();

        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
        bibliotheque.addBike(eb201);
        eb201.setAvailable(true);
        assertTrue(eb201.isAvailable());
        assertTrue(bibliotheque.containsBike(eb201));
        assertTrue(rental1.isActive());
        assertThrows(RentalRejectedException.class, () -> service.rentBike(bob, eb201, bibliotheque, start2));
    }

    @Test
    void empruntRefuse() {
        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");
        Station bibliotheque = new Station("bibliothèque", 1);
        Bike eb201 = new ElectricBike("EB-201", 50);
        bibliotheque.addBike(eb201);
        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime start2 = start1.plusMinutes(5);
        MobilityService service = new MobilityService();

        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
    }

    @Test
    void observerTest() {
        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");
        Station bibliotheque = new Station("bibliothèque", 2);
        Bike eb201 = new ElectricBike("EB-201", 50);
        Bike eb202 = new ElectricBike("EB-202", 70);
        bibliotheque.addBike(eb201);
        bibliotheque.addBike(eb202);
        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime start2 = start1.plusMinutes(5);
        LocalDateTime end1 = start1.plusHours(3);
        
        MobilityService service = new MobilityService();
        RentalStatsObserver stats1 = new RentalStatsObserver();
        RentalStatsObserver stats2 = new RentalStatsObserver();

        RentalAffichageObserver affichage = new RentalAffichageObserver();
        service.addObserver(affichage);
        service.addObserver(stats1);

        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
        service.addObserver(stats2);
        Rental rental2 = service.rentBike(bob, eb202, bibliotheque, start2);

        assertEquals(2, stats1.getNbRentalStarted());
        assertEquals(1, stats2.getNbRentalStarted());
        service.returnBike(rental1, bibliotheque, end1);
        assertEquals(1, stats1.getNbRentalFinished());
        assertEquals(1, stats2.getNbRentalFinished());
    }

    @Test
    void removeObserverStopsNotifications() {
        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");
        Station bibliotheque = new Station("bibliothèque", 2);
        Station campusNord = new Station("CampusNord", 2);
        Bike eb201 = new ElectricBike("EB-201", 50);
        Bike eb202 = new ElectricBike("EB-202", 70);
        bibliotheque.addBike(eb201);
        bibliotheque.addBike(eb202);

        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime start2 = start1.plusMinutes(5);
        LocalDateTime end1 = start1.plusHours(3);
        LocalDateTime end2 = start2.plusHours(1);

        MobilityService service = new MobilityService();
        RentalStatsObserver stats = new RentalStatsObserver();
        service.addObserver(stats);

        Rental rental1 = service.rentBike(alice, eb201, bibliotheque, start1);
        service.returnBike(rental1, campusNord, end1);
        assertEquals(1, stats.getNbRentalStarted());
        assertEquals(1, stats.getNbRentalFinished());

        service.removeObserver(stats);

        Rental rental2 = service.rentBike(bob, eb202, bibliotheque, start2);
        service.returnBike(rental2, campusNord, end2);

        assertEquals(1, stats.getNbRentalStarted());
        assertEquals(1, stats.getNbRentalFinished());
    }

    @Test
    void failingObserverDoesNotBreakServiceOrOtherObservers() {
        User alice = new User("U-1", "Alice");
        Station bibliotheque = new Station("bibliothèque", 2);
        Station campusNord = new Station("CampusNord", 2);
        Bike eb201 = new ElectricBike("EB-201", 50);
        bibliotheque.addBike(eb201);

        LocalDateTime start1 = LocalDateTime.now();
        LocalDateTime end1 = start1.plusHours(3);

        MobilityService service = new MobilityService();
        RentalStatsObserver stats = new RentalStatsObserver();

        RentalObserver observerQuiPlante = new RentalObserver() {
            @Override
            public void onRentalStarted(Rental rental) {
                throw new RuntimeException("panne simulée");
            }

            @Override
            public void onRentalFinished(Rental rental) {
                throw new RuntimeException("panne simulée");
            }
        };

        service.addObserver(observerQuiPlante);
        service.addObserver(stats);

        Rental rental1 = assertDoesNotThrow(() -> service.rentBike(alice, eb201, bibliotheque, start1));
        assertDoesNotThrow(() -> service.returnBike(rental1, campusNord, end1));

        // Le service a survécu et stats a bien reçu les notifications
        assertEquals(1, stats.getNbRentalStarted());
        assertEquals(1, stats.getNbRentalFinished());
    }
}