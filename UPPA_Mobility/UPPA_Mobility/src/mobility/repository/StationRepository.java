package mobility.repository;
import mobility.Station;
import java.util.List;
import mobility.mobility_errors.PersistenceException;

public interface StationRepository {
    void save(List<Station> stations) throws PersistenceException;
    List<Station> load() throws PersistenceException;
}