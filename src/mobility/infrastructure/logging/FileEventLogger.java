package mobility.infrastructure.logging;


import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class FileEventLogger implements EventLogger {
    private final Path PathFile;

    public FileEventLogger(Path PathFile) {
        if(PathFile == null) {
            throw new IllegalArgumentException("Le chemin est vide");
        }
        this.PathFile = PathFile;
    }

    @Override
    public void logInfo(String message) throws IOException {
        writeLine("INFO", message);
    }

    @Override
    public void logError(String message) throws IOException {
        writeLine("ERREUR", message);
    }

    private void writeLine(String level, String message) throws IOException {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String line = "[" + timestamp + "] [" + level + "] " + message;
            Files.writeString(
            PathFile,
            line + System.lineSeparator(),
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
            );
        }
}