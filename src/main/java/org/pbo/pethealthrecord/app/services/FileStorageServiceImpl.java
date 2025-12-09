package org.pbo.pethealthrecord.app.services;

import org.pbo.pethealthrecord.app.utils.FileStorageUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Override
    public String saveFile(MultipartFile file) throws IOException {
        // PERBAIKAN: Buat object (instance) baru, lalu panggil methodnya
        FileStorageUtils utils = new FileStorageUtils();
        return utils.saveFile(file);
    }
}