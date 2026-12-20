package mobility.repository;

import java.util.ArrayList;
import java.util.List;
import mobility.Bike;
import mobility.ElectricBike;
import mobility.Station;
import mobility.mobility_errors.PersistenceException;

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
            message += station.getName() + "|" + station.getCapacity();
            for (Bike bike : station.getListeBike()) {
                if (bike == null) {
                    throw new PersistenceException("Bike = null dans la station " + station.getName());
                }
                String typeVelo = bike.getClass().getSimpleName();
                message += "|" + bike.getId() + "|" + typeVelo + "|" + bike.isAvailable();
                if (bike instanceof ElectricBike eb) {
                    message += "|" + eb.getBatteryLevel();
                }
            }
            message += "\n";
        }
        return message;
    }

}