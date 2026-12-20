import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import mobility.application.MobilityService;
import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Rental;
import mobility.domaine.Station;
import mobility.domaine.User;
import mobility.domaine.mobility_errors.PersistenceException;
import mobility.domaine.mobility_errors.RentalRejectedException;
import mobility.domaine.pricing_strategy.FlatRatePricingStrategy;
import mobility.domaine.pricing_strategy.PerMinutePricingStrategy;
import mobility.domaine.pricing_strategy.PricingStrategy;
import mobility.infrastructure.logging.EventLogger;
import mobility.infrastructure.logging.FileEventLogger;
import mobility.infrastructure.repository.FileStationRepository;
import mobility.infrastructure.repository.InMemoryStationRepository;
import mobility.infrastructure.repository.StationRepository;
import mobility.observer.RentalAffichageObserver;
import mobility.observer.RentalStatsObserver;

public class Main {
    public static void main(String[] args) {
        EventLogger logger = new FileEventLogger(Path.of("mobility.log"));
        MobilityService service = new MobilityService(logger);

        RentalAffichageObserver affichageObserver = new RentalAffichageObserver();
        RentalStatsObserver statsObserver = new RentalStatsObserver();
        service.addObserver(affichageObserver);
        service.addObserver(statsObserver);

        Station campusNord = new Station("CampusNord", 3);
        Station bibliotheque = new Station("Bibliotheque", 3);

        Bike classique = new Bike("B-101", true);
        ElectricBike electriqueOk = new ElectricBike("EB-201", 80);
        ElectricBike electriqueFaible = new ElectricBike("EB-202", 5);

        campusNord.addBike(classique);
        campusNord.addBike(electriqueOk);
        campusNord.addBike(electriqueFaible);

        User alice = new User("U-1", "Alice");
        User bob = new User("U-2", "Bob");

        LocalDateTime debut = LocalDateTime.of(2026, 12, 20, 10, 0);

        // 1. Emprunt valide
        Rental locationAlice = service.rentBike(alice, electriqueOk, campusNord, debut);

        // 2. Emprunt refusé (batterie insuffisante)
        try {
            service.rentBike(bob, electriqueFaible, campusNord, debut.plusMinutes(5));
        } catch (RentalRejectedException e) {
            System.out.println("[REFUS ATTENDU] " + e.getMessage());
        }

        // 3. Retour + calcul des tarifs
        LocalDateTime fin = debut.plusMinutes(25);
        service.returnBike(locationAlice, bibliotheque, fin);

        PricingStrategy forfait = new FlatRatePricingStrategy();
        PricingStrategy minute = new PerMinutePricingStrategy();
        System.out.printf("Tarif forfaitaire : %.2f EUR%n", forfait.calculCost(locationAlice));
        System.out.printf("Tarif a la minute  : %.2f EUR%n", minute.calculCost(locationAlice));

        System.out.println("Stats -> debuts : " + statsObserver.getNbRentalStarted()
                + ", fins : " + statsObserver.getNbRentalFinished());

        // 4. Persistance en mémoire puis sur fichier
        List<Station> stations = List.of(campusNord, bibliotheque);
        StationRepository memoryRepo = new InMemoryStationRepository();
        StationRepository fileRepo = new FileStationRepository(Path.of("stations.txt"));

        try {
            memoryRepo.save(stations);
            List<Station> rechargeesMemoire = memoryRepo.load();
            System.out.println("Stations rechargees (memoire) : " + rechargeesMemoire.size());

            fileRepo.save(stations);
            List<Station> rechargeesFichier = fileRepo.load();
            System.out.println("Stations rechargees (fichier) : " + rechargeesFichier.size());
        } catch (PersistenceException e) {
            System.err.println("Erreur de persistance : " + e.getMessage());
        }
    }
}