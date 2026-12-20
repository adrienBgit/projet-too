package mobility.infrastructure.repository;

import java.util.ArrayList;
import java.util.List;

import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;

public class InMemoryStationRepository implements StationRepository {

    private final StationSerializer serializer;
    private String saveInmemory;

    public InMemoryStationRepository() {
        this.serializer = new StationSerializer();
        this.saveInmemory = null;
    }

    @Override
    public void save(List<Station> stations) throws PersistenceException {
        this.saveInmemory = this.serializer.serializer(stations);
    }

    @Override
    public List<Station> load() throws PersistenceException {
        if (this.saveInmemory == null || this.saveInmemory.isEmpty()) {
            return new ArrayList<>();
        }
        return this.serializer.deSerializer(this.saveInmemory);
    }
}