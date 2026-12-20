package mobility.test;

import java.util.List;

import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;
import mobility.infrastructure.repository.StationSerializer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StationSerializerTest {

    @Test
    void allerRetourNominal_conserveEtatStationsEtVelos() throws PersistenceException {
        StationSerializer serializer = new StationSerializer();

        Station campusNord = new Station("CampusNord", 2);
        Bike b1 = new Bike("B-01", false);
        ElectricBike eb1 = new ElectricBike("EB-01", 85);
        eb1.setAvailable(true);
        campusNord.addBike(b1);
        campusNord.addBike(eb1);

        Station vide = new Station("Sud", 3);

        String texte = serializer.serializer(List.of(campusNord, vide));
        List<Station> resultat = serializer.deSerializer(texte);

        assertEquals(2, resultat.size());
        assertEquals("CampusNord", resultat.get(0).getName());
        assertEquals(2, resultat.get(0).getListeBike().size());
        assertEquals(false, resultat.get(0).getListeBike().get(0).isAvailable());

        Bike veloDeux = resultat.get(0).getListeBike().get(1);
        ElectricBike ebResultat = assertInstanceOf(ElectricBike.class, veloDeux);
        assertEquals("EB-01", ebResultat.getId());
        assertEquals(85, ebResultat.getBatteryLevel());

        assertTrue(resultat.get(1).getListeBike().isEmpty());
    }

    @Test
    void deserialisationInvalide_levePersistenceException() {
        StationSerializer serializer = new StationSerializer();
        String stationCorrompue = "_Nord;1|b1;ElectricBike;true;150";

        assertThrows(PersistenceException.class, () -> serializer.deSerializer(stationCorrompue));
    }
}