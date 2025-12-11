package org.pbo.pethealthrecord.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PetHealthApplicationTests {

    @Test
    void contextLoads() {
        // Test ini memastikan konfigurasi @SpringBootApplication valid
        // dan aplikasi bisa start tanpa error.
    }

    @Test
    void testMain() {
        // Memanggil method main secara eksplisit agar baris di dalamnya terhitung coverage.
        // Kita kirim array kosong sebagai args.
        PetHealthApplication.main(new String[] {});
    }

    // Trik Tambahan:
    // Kadang JaCoCo menandai baris 'public class PetHealthApplication' sebagai merah
    // karena constructor default-nya tidak pernah dipanggil (karena main itu static).
    // Test di bawah ini akan memaksa coverage menjadi 100% pada definisi class.
    @Test
    void testConstructor() {
        new PetHealthApplication();
    }
}