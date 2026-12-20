package mobility.infrastructure.repository;

import java.util.ArrayList;
import java.util.List;

import mobility.domaine.Bike;
import mobility.domaine.ElectricBike;
import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;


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

    public List<Station> deSerializer(String message) throws PersistenceException {
        if (message == null) {
            throw new PersistenceException("Message = null");
        }
        if (message.isEmpty()) {
            return new ArrayList<>();
        }

        List<Station> stations = new ArrayList<>();

        // Découpe en blocs : chaque bloc représente 1 station
        String[] blocks = message.split("_");

        for (String block : blocks) {
            if (block.isEmpty()) {
                continue;
            }
            try {
                // Découpe le bloc station et ses vélos (gère le "||" du serializer actuel)
                String[] parts = block.split("\\|+");
                String[] stationFields = parts[0].split(";", -1);

                if (stationFields.length != 2) {
                    throw new PersistenceException("Format de station invalide : " + parts[0]);
                }

                String nomStation = stationFields[0];
                if (nomStation.isEmpty()) {
                    throw new PersistenceException("Nom de station vide");
                }

                int capaciteStation = Integer.parseInt(stationFields[1]);
                if (capaciteStation < 0) {
                    throw new PersistenceException("Capacité de station invalide : " + capaciteStation);
                }

                Station station = new Station(nomStation, capaciteStation);

                for (int i = 1; i < parts.length; i++) {
                    if (parts[i].isEmpty()) {
                        continue;
                    }

                    String[] bikeFields = parts[i].split(";", -1);
                    if (bikeFields.length != 4) {
                        throw new PersistenceException("Format de vélo invalide : " + parts[i]);
                    }

                    String idVelo = bikeFields[0];
                    String typeVelo = bikeFields[1];
                    String dispoStr = bikeFields[2];
                    int batterie = Integer.parseInt(bikeFields[3]);

                    if (idVelo.isEmpty()) {
                        throw new PersistenceException("Identifiant de vélo vide dans la station : " + nomStation);
                    }

                    if (!"true".equals(dispoStr) && !"false".equals(dispoStr)) {
                        throw new PersistenceException("Disponibilité invalide : " + dispoStr);
                    }
                    boolean available = Boolean.parseBoolean(dispoStr);

                    Bike bike;
                    if ("ElectricBike".equals(typeVelo)) {
                        ElectricBike eb = new ElectricBike(idVelo, batterie);
                        eb.setAvailable(available);
                        bike = eb;
                    } else if ("Bike".equals(typeVelo)) {
                        if (batterie != -1) {
                            throw new PersistenceException("Batterie inattendue pour un Bike classique : " + batterie);
                        }
                        bike = new Bike(idVelo, available);
                    } else {
                        throw new PersistenceException("Type de vélo inconnu : " + typeVelo);
                    }

                    if (station.isFull()) {
                        throw new PersistenceException("Capacité dépassée pour la station : " + nomStation);
                    }
                    station.addBike(bike);
                }

                stations.add(station);
            } catch (IllegalArgumentException | IllegalStateException e) {
                throw new PersistenceException("Erreur lors de la désérialisation : " + block, e);
            }
        }

        return stations;
    }
}