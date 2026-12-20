package mobility.infrastructure.repository;
import java.util.List;

import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;

public interface StationRepository {
    void save(List<Station> stations) throws PersistenceException;
    List<Station> load() throws PersistenceException;
}