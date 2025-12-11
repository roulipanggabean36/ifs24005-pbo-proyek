package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTests {

    @Test
    void testSuccessResponse() {
        String data = "Test Data";
        ApiResponse<String> response = ApiResponse.success(data);

        assertEquals(200, response.getStatus());
        assertEquals("Success", response.getMessage());
        assertEquals("Test Data", response.getData());
    }

    @Test
    void testErrorResponse() {
        ApiResponse<Object> response = ApiResponse.error(404, "Not Found");

        assertEquals(404, response.getStatus());
        assertEquals("Not Found", response.getMessage());
        assertNull(response.getData());
    }

    @Test
    void testManualSetters() {
        ApiResponse<Integer> res = new ApiResponse<>();
        res.setStatus(500);
        res.setMessage("Error");
        res.setData(100);

        assertEquals(500, res.getStatus());
        assertEquals("Error", res.getMessage());
        assertEquals(100, res.getData());
    }
}