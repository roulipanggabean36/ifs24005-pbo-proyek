package org.pbo.pethealthrecord.app.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FileStorageUtilsTests {

    @Test
    void testGetFileExtension() {
        // Test file normal
        assertEquals(".jpg", FileStorageUtils.getFileExtension("foto.jpg"));
        
        // Test file tanpa ekstensi
        assertEquals("", FileStorageUtils.getFileExtension("readme"));
        
        // Test input null
        assertEquals("", FileStorageUtils.getFileExtension(null));
    }
}