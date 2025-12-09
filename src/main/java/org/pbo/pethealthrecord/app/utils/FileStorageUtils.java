// Lokasi: src/main/java/org/pbo/pethealthrecord/app/utils/FileStorageUtils.java
package org.pbo.pethealthrecord.app.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.stereotype.Component;

@Component
public class FileStorageUtils {

    private final Path fileStorageLocation = Paths.get("./uploads").toAbsolutePath().normalize();

    public FileStorageUtils() throws IOException {
        Files.createDirectories(this.fileStorageLocation);
    }

    // FIX ERROR: Memastikan method saveFile ada
    public String saveFile(MultipartFile file) throws IOException { 
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path targetLocation = this.fileStorageLocation.resolve(fileName);
        Files.copy(file.getInputStream(), targetLocation);
        return fileName; 
    }
}