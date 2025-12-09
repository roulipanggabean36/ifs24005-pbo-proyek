package org.pbo.pethealthrecord.app.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.configs.AuthContext;
import org.pbo.pethealthrecord.app.dto.PetRequest;
import org.pbo.pethealthrecord.app.dto.PetResponse;
import org.pbo.pethealthrecord.app.entities.Pet;
import org.pbo.pethealthrecord.app.repositories.PetRepository;

@ExtendWith(MockitoExtension.class)
public class PetServiceTests {

    @Mock private PetRepository petRepository;
    @Mock private FileStorageService fileStorageService;
    @InjectMocks private PetService petService;

    private final UUID USER_ID = UUID.randomUUID();
    private final UUID PET_ID = UUID.randomUUID();

    @Test
    @DisplayName("findById: Sukses mengembalikan data pet jika user pemiliknya")
    void testFindById_Success() {
        Pet pet = new Pet();
        pet.setId(PET_ID);
        pet.setUserId(USER_ID);
        pet.setName("Buddy");

        when(petRepository.findById(PET_ID)).thenReturn(Optional.of(pet));

        try (MockedStatic<AuthContext> mockedAuth = Mockito.mockStatic(AuthContext.class)) {
            mockedAuth.when(AuthContext::getUserId).thenReturn(USER_ID);

            // PERBAIKAN: Return type bukan lagi Optional
            PetResponse response = petService.findById(PET_ID);

            assertNotNull(response);
            assertEquals("Buddy", response.getName());
        }
    }

    @Test
    @DisplayName("findById: Gagal (Unauthorized) jika user bukan pemilik")
    void testFindById_Failure_UnauthorizedAccess() {
        Pet pet = new Pet();
        pet.setId(PET_ID);
        pet.setUserId(UUID.randomUUID()); // ID user lain

        // Mocking repo agar menemukan pet
        when(petRepository.findById(PET_ID)).thenReturn(Optional.of(pet));

        try (MockedStatic<AuthContext> mockedAuth = Mockito.mockStatic(AuthContext.class)) {
            mockedAuth.when(AuthContext::getUserId).thenReturn(USER_ID); // User yang sedang login

            // PERBAIKAN: Harapan error RuntimeException (Unauthorized access)
            RuntimeException exception = assertThrows(RuntimeException.class, () -> {
                petService.findById(PET_ID);
            });
            
            assertEquals("Unauthorized access", exception.getMessage());
        }
    }

    @Test
    @DisplayName("create: Sukses menyimpan pet baru")
    void testCreate_Success() {
        PetRequest request = new PetRequest();
        request.setName("Kitty");
        request.setBirthDate("2023-01-01");

        Pet savedPet = new Pet();
        savedPet.setId(PET_ID);
        savedPet.setName("Kitty");
        savedPet.setDateOfBirth("2023-01-01");

        when(petRepository.save(any(Pet.class))).thenReturn(savedPet);

        try (MockedStatic<AuthContext> mockedAuth = Mockito.mockStatic(AuthContext.class)) {
            mockedAuth.when(AuthContext::getUserId).thenReturn(USER_ID);

            PetResponse response = petService.create(request);

            assertNotNull(response);
            assertEquals("Kitty", response.getName());
            verify(petRepository, times(1)).save(any(Pet.class));
        }
    }
}