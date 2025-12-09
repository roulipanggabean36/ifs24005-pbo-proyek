package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HealthRecordResponseTests {

    @Test
    void testGetterSetter() {
        HealthRecordResponse response = new HealthRecordResponse();
        UUID id = UUID.randomUUID();
        
        response.setId(id);
        response.setDiagnosis("Healthy");
        
        // PERBAIKAN: Hapus setCreatedAt karena field itu tidak ada di DTO Response
        // response.setCreatedAt(...); 

        assertEquals(id, response.getId());
        assertEquals("Healthy", response.getDiagnosis());
    }
}