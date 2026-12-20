package mobility.infrastructure.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.ArrayList;

import mobility.domaine.Station;
import mobility.domaine.mobility_errors.PersistenceException;


public class FileStationRepository implements StationRepository{
    
    private final Path filePath;
    private final StationSerializer serializer;


    //Constructeur
    public FileStationRepository(Path filePath){
        if(filePath == null){
            throw new IllegalArgumentException("filePath ne doit pas être null");
        }
        this.filePath = filePath;
        this.serializer = new StationSerializer();
    }


    @Override
    public void save(List<Station> stations) throws PersistenceException {
        String texte = this.serializer.serializer(stations);
        try {
            Files.writeString(
            this.filePath,
            texte,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING);
        } catch (Exception e) {
            throw new PersistenceException("Erreur lors de la sauvegarde dans le fichier : " + this.filePath, e);
        }
    }

    @Override
    public List<Station> load() throws PersistenceException {
        if (Files.notExists(this.filePath)){
            return new ArrayList<>();
        }
        try{
            String texte = Files.readString(this.filePath);
            return this.serializer.deSerializer(texte);
        } catch(IOException e){
            throw new PersistenceException("Erreur lors de la lecture du fichier : " + this.filePath, e);
        }
    }
}