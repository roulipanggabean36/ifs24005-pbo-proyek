package org.pbo.pethealthrecord.app.services;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface FileStorageService {
    // Mendefinisikan method saveFile agar dikenali oleh Test dan Service
    String saveFile(MultipartFile file) throws IOException;
}