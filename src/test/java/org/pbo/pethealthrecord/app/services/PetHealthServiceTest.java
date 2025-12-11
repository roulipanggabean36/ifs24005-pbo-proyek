package org.pbo.pethealthrecord.app.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.dto.PetHealthForm;
import org.pbo.pethealthrecord.app.entities.PetHealth;
import org.pbo.pethealthrecord.app.repositories.PetHealthRepository;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetHealthServiceTest {

    @InjectMocks
    private PetHealthService service;

    @Mock
    private PetHealthRepository repo;

    @Mock
    private FileStorageService storage;

    @Mock
    private MultipartFile mockFile;

    // --- 1. GET ALL ---
    @Test
    void getAll() {
        UUID userId = UUID.randomUUID();
        when(repo.findByUserId(userId)).thenReturn(Collections.emptyList());
        
        var result = service.getAll(userId);
        
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // --- 2. GET BY ID ---
    @Test
    void getById_Found() {
        UUID id = UUID.randomUUID();
        PetHealth pet = new PetHealth();
        when(repo.findById(id)).thenReturn(Optional.of(pet));

        PetHealth result = service.getById(id);

        assertNotNull(result);
    }

    @Test
    void getById_NotFound() {
        UUID id = UUID.randomUUID();
        when(repo.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.getById(id));
    }

    // --- 3. SAVE SCENARIOS (Branch Coverage) ---
    
    @Test
    void save_WithImage() {
        // Skenario 1: Image Valid (Masuk if)
        PetHealthForm form = new PetHealthForm();
        form.setImage(mockFile);
        
        // Mock file tidak kosong
        when(mockFile.isEmpty()).thenReturn(false);
        when(storage.store(mockFile)).thenReturn("path/image.jpg");

        service.save(form, UUID.randomUUID());

        // Pastikan disimpan dan storage dipanggil
        verify(storage, times(1)).store(mockFile);
        verify(repo, times(1)).save(any(PetHealth.class));
    }

    @Test
    void save_WithNullImage() {
        // Skenario 2: Image Null (Skip if dari awal)
        PetHealthForm form = new PetHealthForm();
        form.setImage(null);

        service.save(form, UUID.randomUUID());

        // Storage tidak boleh dipanggil
        verify(storage, never()).store(any());
        verify(repo, times(1)).save(any(PetHealth.class));
    }

    @Test
    void save_WithEmptyImage() {
        // Skenario 3: Image Ada tapi Kosong (Skip if di kondisi kedua)
        PetHealthForm form = new PetHealthForm();
        form.setImage(mockFile);

        // Mock file kosong (size 0)
        when(mockFile.isEmpty()).thenReturn(true);

        service.save(form, UUID.randomUUID());

        // Storage tidak boleh dipanggil
        verify(storage, never()).store(any());
        verify(repo, times(1)).save(any(PetHealth.class));
    }

    // --- 4. UPDATE SCENARIOS (Branch Coverage) ---

    @Test
    void update_WithImage() {
        // Skenario 1: Update dengan Gambar baru
        UUID id = UUID.randomUUID();
        PetHealth existing = new PetHealth();
        PetHealthForm form = new PetHealthForm();
        form.setImage(mockFile);

        when(repo.findById(id)).thenReturn(Optional.of(existing));
        when(mockFile.isEmpty()).thenReturn(false);
        when(storage.store(mockFile)).thenReturn("new/path.jpg");

        service.update(id, form);

        verify(storage, times(1)).store(mockFile);
        verify(repo, times(1)).save(existing);
    }

    @Test
    void update_WithNullImage() {
        // Skenario 2: Update tanpa upload gambar (Null)
        UUID id = UUID.randomUUID();
        PetHealth existing = new PetHealth();
        PetHealthForm form = new PetHealthForm();
        form.setImage(null);

        when(repo.findById(id)).thenReturn(Optional.of(existing));

        service.update(id, form);

        verify(storage, never()).store(any());
        verify(repo, times(1)).save(existing);
    }

    @Test
    void update_WithEmptyImage() {
        // Skenario 3: Update dengan file kosong
        UUID id = UUID.randomUUID();
        PetHealth existing = new PetHealth();
        PetHealthForm form = new PetHealthForm();
        form.setImage(mockFile);

        when(repo.findById(id)).thenReturn(Optional.of(existing));
        when(mockFile.isEmpty()).thenReturn(true);

        service.update(id, form);

        verify(storage, never()).store(any());
        verify(repo, times(1)).save(existing);
    }
    
    // --- 5. DELETE ---
    @Test
    void delete() {
        UUID id = UUID.randomUUID();
        service.delete(id);
        verify(repo).deleteById(id);
    }
}