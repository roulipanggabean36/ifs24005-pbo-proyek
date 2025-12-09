// src/test/java/org/delcom/app/configs/AuthContextTests.java

package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;

public class AuthContextTests {

    private final UUID TEST_USER_ID = UUID.randomUUID();
    
    // Asumsi: Kita menggunakan ThreadLocal based AuthContext (seperti yang kita rencanakan)

    @AfterEach
    void tearDown() {
        // Pastikan context selalu bersih setelah setiap tes
        AuthContext.clear();
    }

    @Test
    @DisplayName("Memastikan set dan get UserId berfungsi dengan benar")
    void testSetAndGetUserId() {
        // ACT
        // Memanggil setUserId(UUID)
        AuthContext.setUserId(TEST_USER_ID); 
        
        // ASSERT
        // Memanggil getUserId() yang mengembalikan UUID
        assertEquals(TEST_USER_ID, AuthContext.getUserId()); 
        assertTrue(AuthContext.isAuthenticated());
    }

    @Test
    @DisplayName("Memastikan clearUserId menyebabkan error saat getUserId")
    void testClearUserId() {
        // ARRANGE
        AuthContext.setUserId(TEST_USER_ID);
        
        // ACT
        AuthContext.clear();
        
        // ASSERT: getUserId() seharusnya melempar IllegalStateException
        assertThrows(IllegalStateException.class, AuthContext::getUserId);
        assertTrue(!AuthContext.isAuthenticated());
    }
    
    @Test
    @DisplayName("Menguji isolasi data UUID antar thread")
    void testIsolationBetweenThreads() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        UUID thread1Id = UUID.fromString("11111111-1111-1111-1111-111111111111");
        UUID thread2Id = UUID.fromString("22222222-2222-2222-2222-222222222222");
        
        // Thread 1: Set ID A
        AuthContext.setUserId(thread1Id); 
        
        // Thread 2: Set ID B
        new Thread(() -> {
            try {
                AuthContext.setUserId(thread2Id);
                assertEquals(thread2Id, AuthContext.getUserId(), "Thread 2 harus membaca ID-nya sendiri");
            } finally {
                AuthContext.clear();
                latch.countDown();
            }
        }).start();
        
        latch.await(); 
        
        // ASSERT Thread 1: Memastikan ID Thread 1 tidak berubah
        assertEquals(thread1Id, AuthContext.getUserId(), "Thread 1 ID harus tetap tidak terpengaruh");
    }
}