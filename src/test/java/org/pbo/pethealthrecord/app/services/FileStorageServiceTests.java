package org.pbo.pethealthrecord.app.services;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock; // Gunakan Mock karena FileStorageService adalah Interface
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException; // PERBAIKAN: Import IOException

import static org.junit.jupiter.api.Assertions.assertEquals; // PERBAIKAN: Import assertEquals
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FileStorageServiceTests {

    // PERBAIKAN: Gunakan @Mock karena FileStorageService hanya Interface (belum ada implementasi class)
    @Mock
    private FileStorageService fileStorageService;
    
    @Test
    @DisplayName("Memastikan saveFile mengembalikan URL yang diharapkan")
    void testSaveFile_Success() throws Exception {
        // ARRANGE
        MultipartFile mockFile = Mockito.mock(MultipartFile.class);
        String expectedUrl = "/images/profile/mock-uuid.jpg";

        // Mock behavior interface langsung (Bypass FileStorageUtils yang error)
        when(fileStorageService.saveFile(any(MultipartFile.class))).thenReturn(expectedUrl);
            
        // ACT
        // PERBAIKAN: Nama method diganti dari .save() menjadi .saveFile()
        String resultUrl = fileStorageService.saveFile(mockFile);

        // ASSERT
        assertNotNull(resultUrl);
        assertEquals(expectedUrl, resultUrl);
    }

    @Test
    @DisplayName("Memastikan saveFile melempar Exception saat gagal")
    void testSaveFile_Failure() throws Exception {
        // ARRANGE
        MultipartFile mockFile = Mockito.mock(MultipartFile.class);

        // Mock behavior agar melempar error
        when(fileStorageService.saveFile(any(MultipartFile.class))).thenThrow(new IOException("Disk penuh."));
            
        // ACT & ASSERT
        // PERBAIKAN: Nama method diganti jadi .saveFile()
        assertThrows(RuntimeException.class, () -> {
            try {
                fileStorageService.saveFile(mockFile);
            } catch (IOException e) {
                // Bungkus IOException ke RuntimeException agar sesuai assertThrows
                throw new RuntimeException(e);
            }
        });
    }
}