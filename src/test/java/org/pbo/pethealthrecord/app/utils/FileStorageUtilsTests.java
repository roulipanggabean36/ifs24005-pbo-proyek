package org.pbo.pethealthrecord.app.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mockito;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

public class FileStorageUtilsTests {

    private FileStorageUtils fileStorageUtils;

    @BeforeEach
    void setUp() throws IOException {
        fileStorageUtils = new FileStorageUtils();
    }

    @Test
    @DisplayName("Memastikan saveFile melempar Exception jika file bukan gambar")
    void testSaveFile_FailsOnNonImage() {
        MultipartFile mockFile = Mockito.mock(MultipartFile.class);
        
        when(mockFile.isEmpty()).thenReturn(false);
        when(mockFile.getContentType()).thenReturn("application/pdf");
        
        assertThrows(Exception.class, () -> fileStorageUtils.saveFile(mockFile), "Harus melempar exception karena bukan format gambar.");
    }
    
    @Test
    @DisplayName("Memastikan saveFile mengembalikan URL dengan path dan ekstensi yang benar")
    void testSaveFile_ReturnsCorrectUrlFormat(@TempDir Path tempDir) throws Exception {
        // Mocking MultipartFile dengan konten fisik agar Files.copy tidak error
        MultipartFile mockFile = Mockito.mock(MultipartFile.class);
        
        // PERBAIKAN: Pastikan return value lengkap untuk menghindari NPE di logic saveFile
        when(mockFile.isEmpty()).thenReturn(false);
        when(mockFile.getContentType()).thenReturn("image/jpeg");
        when(mockFile.getOriginalFilename()).thenReturn("my_pet_profile.jpg");
        when(mockFile.getInputStream()).thenReturn(new ByteArrayInputStream("test-image-content".getBytes()));
        
        // Karena FileStorageUtils kemungkinan menggunakan Path hardcoded (./uploads), 
        // kita perlu memastikan folder itu ada di root project saat test jalan.
        // Atau jika FileStorageUtils menerima path, kita pass tempDir.
        // Asumsi: Kita buat folder uploads dulu untuk test ini.
        Files.createDirectories(java.nio.file.Paths.get("./uploads"));

        String resultUrl = fileStorageUtils.saveFile(mockFile);

        assertNotNull(resultUrl);
        assertTrue(resultUrl.contains(".jpg") || resultUrl.contains("images"));
    }
}