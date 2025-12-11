package org.pbo.pethealthrecord.app.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

@ExtendWith(MockitoExtension.class)
class FileStorageServiceTests {

    // JUnit 5 akan otomatis membuat folder temp dan menghapusnya setelah test selesai
    @TempDir
    Path tempDir;

    @Mock
    MultipartFile mockFile;

    // --- TEST 1: Init Berhasil ---
    @Test
    void init_Success() {
        // Gunakan folder temp sebagai lokasi upload
        String uploadDir = tempDir.resolve("uploads").toString();
        
        FileStorageService service = new FileStorageService(uploadDir);

        // PERBAIKAN: Tambahkan assertNotNull agar variabel 'service' dianggap terpakai
        assertNotNull(service);

        // Pastikan folder benar-benar terbuat
        assertTrue(Files.exists(Path.of(uploadDir)));
        assertTrue(Files.isDirectory(Path.of(uploadDir)));
    }

    // --- TEST 2: Init Gagal (Masuk catch IOException) ---
    @Test
    void init_Failure_ShouldThrowRuntimeException() throws IOException {
        // Trik: Buat sebuah FILE biasa dengan nama "uploads"
        Path fileAsFolder = tempDir.resolve("blocked_folder");
        Files.createFile(fileAsFolder);

        // Coba inisialisasi service dengan path FILE tersebut.
        // Files.createDirectories() akan gagal (IOException) jika path tsb sudah ada tapi berupa FILE.
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            new FileStorageService(fileAsFolder.toString());
        });

        assertEquals("Gagal membuat folder upload", ex.getMessage());
    }

    // --- TEST 3: Store - File Null ---
    @Test
    void store_WhenFileIsNull_ShouldReturnNull() {
        FileStorageService service = new FileStorageService(tempDir.toString());
        
        assertNull(service.store(null));
    }

    // --- TEST 4: Store - File Empty ---
    @Test
    void store_WhenFileIsEmpty_ShouldReturnNull() {
        FileStorageService service = new FileStorageService(tempDir.toString());
        
        when(mockFile.isEmpty()).thenReturn(true);
        
        assertNull(service.store(mockFile));
    }

    // --- TEST 5: Store - Berhasil (Happy Path) ---
    @Test
    void store_Success_ShouldSaveFile() throws IOException {
        FileStorageService service = new FileStorageService(tempDir.toString());

        // Setup Mock File
        when(mockFile.isEmpty()).thenReturn(false);
        when(mockFile.getOriginalFilename()).thenReturn("test.jpg");
        // Isi file dummy
        when(mockFile.getInputStream()).thenReturn(new ByteArrayInputStream("dummy content".getBytes()));

        String storedFilename = service.store(mockFile);

        assertNotNull(storedFilename);
        assertTrue(storedFilename.contains("test.jpg")); // Pastikan nama asli ada
        
        // Pastikan file fisik ada di folder temp
        File savedFile = tempDir.resolve(storedFilename).toFile();
        assertTrue(savedFile.exists());
    }

    // --- TEST 6: Store - Gagal IO (Masuk catch IOException) ---
    @Test
    void store_Failure_ShouldThrowRuntimeException() throws IOException {
        FileStorageService service = new FileStorageService(tempDir.toString());

        when(mockFile.isEmpty()).thenReturn(false);
        // Paksa getInputStream melempar IOException
        when(mockFile.getInputStream()).thenThrow(new IOException("Disk Full"));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            service.store(mockFile);
        });

        assertEquals("Gagal menyimpan file", ex.getMessage());
    }
}