package mobility.repository;

import java.util.ArrayList;
import java.util.List;
import mobility.Bike;
import mobility.ElectricBike;
import mobility.Station;
import mobility.mobility_errors.PersistenceException;


// _nomstation1;capacitestation1|idvelo1;typevelo1;isavailable1;batterievelo1|idvelo2;typevelo2;isavailable2;batterievelo2



public class StationSerializer {

    public String serializer(List<Station> stations) throws PersistenceException {
        if (stations == null) {
            throw new PersistenceException("Stations = null");
        }

        String message = "";
        for (Station station : stations) {
            if (station == null) {
                throw new PersistenceException("Station = null");
            }
            message += "_" + station.getName() + ";" + station.getCapacity() + "|";
            for (Bike bike : station.getListeBike()) {
                if (bike == null) {
                    throw new PersistenceException("Bike = null dans la station " + station.getName());
                }
                int niveauBatterie = -1;
                String typeVelo = bike.getClass().getSimpleName();
                if (bike instanceof ElectricBike eb) {
                    niveauBatterie = eb.getBatteryLevel();
                }
                message += "|" + bike.getId() + ";" + typeVelo + ";" + bike.isAvailable() + ";" + niveauBatterie;
            }
        }
        return message;
    }

}