import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

import mobility.application.MobilityService;
import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Rental;
import mobility.domaine.Station;
import mobility.domaine.User;
import mobility.domaine.mobility_errors.PersistenceException;
import mobility.domaine.pricing_strategy.FlatRatePricingStrategy;
import mobility.domaine.pricing_strategy.PerMinutePricingStrategy;
import mobility.domaine.pricing_strategy.PricingStrategy;
import mobility.infrastructure.repository.FileStationRepository;
import mobility.infrastructure.repository.StationRepository;
import mobility.observer.RentalStatsObserver;

public class Main {
    public static void main(String[] args) {
        Path saveFile = Paths.get("stationsscenario1.txt");
        StationRepository repository = new FileStationRepository(saveFile);

        MobilityService service = new MobilityService();
        RentalStatsObserver statsObserver = new RentalStatsObserver();
        service.addObserver(statsObserver);

        List<Station> stations;
        try {
            if (Files.notExists(saveFile)) {
                System.out.println("[INIT] Nouveau jeu de stations cree");

                Station campusNord = new Station("CampusNord", 10);
                Bike eb01 = new ElectricBike("EB-01", 100);
                Bike b01 = new Bike("B-01", true);

                Station bibliotheque = new Station("Bibliotheque", 7);
                Bike eb02 = new ElectricBike("EB-02", 88);
                Bike b02 = new Bike("B-02", true);

                campusNord.addBike(b01);
                campusNord.addBike(eb01);
                bibliotheque.addBike(b02);
                bibliotheque.addBike(eb02);

                stations = List.of(campusNord, bibliotheque);
            } else {
                System.out.println("[LOAD] Donnees recuperees depuis le disque");
                stations = repository.load();
            }

            if (stations.size() >= 2 && !stations.get(0).getListeBike().isEmpty()) {
                Station origine = stations.get(0);
                Station destination = stations.get(1);
                Bike veloEmprunte = origine.getListeBike().get(0);
                User user1 = new User("U-1", "Alice");

                LocalDateTime debut = LocalDateTime.of(2026, 12, 18, 9, 0);
                LocalDateTime fin = debut.plusMinutes(25);

                System.out.println("\n--- Simulation trajet ---");
                Rental location = service.rentBike(user1, veloEmprunte, origine, debut);
                service.returnBike(location, destination, fin);

                PricingStrategy strategieMinute = new PerMinutePricingStrategy();
                PricingStrategy strategieForfait = new FlatRatePricingStrategy();

                double coutMinute = strategieMinute.calculCost(location);
                double coutForfait = strategieForfait.calculCost(location);

                System.out.printf("Tarif minute  : %.2f EUR%n", coutMinute);
                System.out.printf("Tarif forfait : %.2f EUR%n", coutForfait);
                System.out.println("Suivi         : " + statsObserver.getNbRentalStarted()
                        + " depart(s) / " + statsObserver.getNbRentalFinished() + " arrivee(s)");
            }

            repository.save(stations);

            List<Station> reloaded = repository.load();
            System.out.println("\n--- Apercu apres sauvegarde (" + saveFile.getFileName() + ") ---");
            System.out.println("Stations : " + reloaded.size());
            for (Station s : reloaded) {
                System.out.println("- " + s.getName() + " [" + s.getListeBike().size() + "/" + s.getCapacity() + "]");
                for (Bike b : s.getListeBike()) {
                    if (b instanceof ElectricBike eb) {
                        System.out.println("   - VAE " + eb.getId() + " (" + eb.getBatteryLevel() + "%)");
                    } else {
                        System.out.println("   - Velo " + b.getId());
                    }
                }
            }
        } catch (PersistenceException e) {
            System.err.println("[ERREUR] Sauvegarde/chargement impossible : " + e.getMessage());
        }
    }
}