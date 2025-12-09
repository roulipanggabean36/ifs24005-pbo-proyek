package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;      // Import ini PENTING untuk findAllByUserId
import java.util.Optional;  // Import ini PENTING untuk findByIdAndUserId
import java.util.UUID;      // Import untuk tipe data ID

@Repository
public interface PetRepository extends JpaRepository<Pet, UUID> {

    /**
     * Mencari satu Pet berdasarkan ID-nya DAN ID User pemiliknya.
     * Ini digunakan untuk memastikan user hanya bisa melihat/mengedit hewan miliknya sendiri.
     */
    Optional<Pet> findByIdAndUserId(UUID id, UUID userId);

    /**
     * Mencari SEMUA Pet yang dimiliki oleh User tertentu.
     * Method ini wajib ada agar PetServiceTests tidak error.
     */
    List<Pet> findAllByUserId(UUID userId);
}