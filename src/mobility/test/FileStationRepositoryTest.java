package mobility.test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;
import mobility.infrastructure.repository.FileStationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileStationRepositoryTest {

    @TempDir
    Path tempDir;

    @Test
    void savePuisLoad_conserveStationsVelosEtBatterie() throws PersistenceException {
        Path fichier = tempDir.resolve("stations.txt");
        FileStationRepository repo = new FileStationRepository(fichier);

        Station nord = new Station("Nord", 2);
        Bike classique = new Bike("B-10", true);
        ElectricBike electrique = new ElectricBike("EB-10", 90);
        electrique.setAvailable(false);
        nord.addBike(classique);
        nord.addBike(electrique);

        Station sud = new Station("Sud", 3);

        repo.save(List.of(nord, sud));
        List<Station> rechargees = repo.load();

        assertEquals(2, rechargees.size());

        Station nordRechargee = rechargees.get(0);
        assertEquals("Nord", nordRechargee.getName());
        assertEquals(2, nordRechargee.getCapacity());
        assertEquals(2, nordRechargee.getListeBike().size());

        Bike velo0 = nordRechargee.getListeBike().get(0);
        assertEquals("B-10", velo0.getId());
        assertEquals(true, velo0.isAvailable());

        ElectricBike velo1 = assertInstanceOf(ElectricBike.class, nordRechargee.getListeBike().get(1));
        assertEquals("EB-10", velo1.getId());
        assertEquals(false, velo1.isAvailable());
        assertEquals(90, velo1.getBatteryLevel());

        Station sudRechargee = rechargees.get(1);
        assertEquals("Sud", sudRechargee.getName());
        assertEquals(3, sudRechargee.getCapacity());
        assertTrue(sudRechargee.getListeBike().isEmpty());
    }

    @Test
    void load_fichierInvalide_levePersistenceException() throws Exception {
        Path fichier = tempDir.resolve("corrompu.txt");
        Files.writeString(fichier, "_Nord;1|b1;ElectricBike;true;150", StandardCharsets.UTF_8);

        FileStationRepository repo = new FileStationRepository(fichier);

        assertThrows(PersistenceException.class, repo::load);
    }
}