package mobility.test;

import java.util.List;

import org.junit.jupiter.api.Test;

import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;
import mobility.infrastructure.repository.InMemoryStationRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InMemoryStationRepositoryTest {

    @Test
    void savePuisLoad_conserveEtatEtIsoleDesMutations() throws PersistenceException {
        InMemoryStationRepository repo = new InMemoryStationRepository();
        assertTrue(repo.load().isEmpty());

        Station campusNord = new Station("CampusNord", 2);
        Bike b1 = new Bike("B-01", true);
        ElectricBike eb01 = new ElectricBike("EB-01", 85);
        eb01.setAvailable(false);
        campusNord.addBike(b1);
        campusNord.addBike(eb01);

        repo.save(List.of(campusNord));

        // Mutation après sauvegarde : ne doit pas altérer le chargement
        b1.setAvailable(false);
        campusNord.removeBike(b1);

        List<Station> rechargees = repo.load();
        assertEquals(1, rechargees.size());
        assertEquals(2, rechargees.get(0).getListeBike().size());
        assertTrue(rechargees.get(0).getListeBike().get(0).isAvailable());

        ElectricBike eb = assertInstanceOf(ElectricBike.class, rechargees.get(0).getListeBike().get(1));
        assertEquals(85, eb.getBatteryLevel());
    }
}