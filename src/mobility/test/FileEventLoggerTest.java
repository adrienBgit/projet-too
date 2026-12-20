package mobility.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import mobility.infrastructure.logging.EventLogger;
import mobility.infrastructure.logging.FileEventLogger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileEventLoggerTest {
    @Test 
    void writesInfo(@TempDir Path dir) 
    throws IOException { 
    Path file = dir.resolve("test.log"); 

    EventLogger logger = new FileEventLogger(file); 

    logger.logInfo("Rental accepted"); 

    String content = Files.readString(file); 

    assertTrue(content.contains("INFO")); 
    assertTrue(content.contains( "Rental accepted"));
    }
}
