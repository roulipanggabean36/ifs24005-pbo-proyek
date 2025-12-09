package org.pbo.pethealthrecord.app.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseFixer implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> [DATABASE] Mengonfigurasi Tabel Lengkap...");

        try {
            // Hapus tabel lama jika ingin reset bersih (Opsional, nyalakan jika error struktur)
            // jdbcTemplate.execute("DROP TABLE IF EXISTS health_records CASCADE");
            // jdbcTemplate.execute("DROP TABLE IF EXISTS pets CASCADE");
            // jdbcTemplate.execute("DROP TABLE IF EXISTS auth_tokens CASCADE");
            // jdbcTemplate.execute("DROP TABLE IF EXISTS users CASCADE");

            // 1. Tabel USERS
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id UUID NOT NULL PRIMARY KEY, " +
                    "username VARCHAR(255) NOT NULL UNIQUE, " +
                    "email VARCHAR(255) NOT NULL, " +
                    "password VARCHAR(255) NOT NULL, " +
                    "created_at TIMESTAMP, " +
                    "updated_at TIMESTAMP)");

            // 2. Tabel AUTH_TOKENS
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS auth_tokens (" +
                    "id UUID NOT NULL PRIMARY KEY, " +
                    "user_id UUID NOT NULL, " +
                    "token VARCHAR(500), " +
                    "expires_at TIMESTAMP, " +
                    "created_at TIMESTAMP, " +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE)");

            // 3. Tabel PETS (Hewan) - Mendukung Upload Gambar (image_data TEXT untuk Base64)
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS pets (" +
                    "id UUID NOT NULL PRIMARY KEY, " +
                    "user_id UUID NOT NULL, " +
                    "name VARCHAR(255), " +
                    "species VARCHAR(255), " +
                    "breed VARCHAR(255), " +
                    "gender VARCHAR(50), " +
                    "date_of_birth DATE, " +
                    "image_data TEXT, " + // Menyimpan gambar sebagai text Base64
                    "created_at TIMESTAMP, " +
                    "updated_at TIMESTAMP, " +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE)");

            // 4. Tabel HEALTH_RECORDS (Untuk Fitur Chart/Grafik)
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS health_records (" +
                    "id UUID NOT NULL PRIMARY KEY, " +
                    "pet_id UUID NOT NULL, " +
                    "checkup_date DATE, " +
                    "weight DOUBLE PRECISION, " + // Data untuk grafik berat badan
                    "notes TEXT, " +
                    "diagnosis VARCHAR(255), " +
                    "created_at TIMESTAMP, " +
                    "FOREIGN KEY (pet_id) REFERENCES pets(id) ON DELETE CASCADE)");

            System.out.println(">>> [DATABASE] SUKSES! Semua tabel siap.");
        } catch (Exception e) {
            System.err.println(">>> [DATABASE] INFO: " + e.getMessage());
        }
    }
}