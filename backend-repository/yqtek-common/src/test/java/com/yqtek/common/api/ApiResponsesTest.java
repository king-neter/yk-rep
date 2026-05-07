package com.yqtek.common.api;

import com.yqtek.common.enums.CommonResponseCode;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApiResponsesTest {

    @Test
    void successResponseUsesCommonDefaults() {
        ApiResponse<Map<String, String>> response = ApiResponses.success(Map.of("id", "uap"));

        assertTrue(response.isSuccess());
        assertEquals("success", response.getStatus());
        assertEquals("SUCCESS", response.getCode());
        assertEquals("success", response.getMessage());
        assertEquals(Map.of("id", "uap"), response.getData());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void failResponseUsesResponseCodeAndMessage() {
        ApiResponse<Void> response = ApiResponses.fail(CommonResponseCode.BAD_REQUEST, "Invalid request");

        assertFalse(response.isSuccess());
        assertEquals("fail", response.getStatus());
        assertEquals("BAD_REQUEST", response.getCode());
        assertEquals("Invalid request", response.getMessage());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void pageResponseCalculatesNavigationFields() {
        PageResponse<String> response = PageResponse.of(List.of("a", "b"), 21L, 2L, 10L);

        assertEquals(List.of("a", "b"), response.getRecords());
        assertEquals(21L, response.getTotal());
        assertEquals(2L, response.getPage());
        assertEquals(10L, response.getSize());
        assertEquals(3L, response.getPages());
        assertTrue(response.isHasPrevious());
        assertTrue(response.isHasNext());
    }

    @Test
    void pageResponseRefreshesNavigationAfterSetters() {
        PageResponse<String> response = PageResponse.empty(1L, 10L);

        response.setTotal(20L);
        response.setPage(2L);

        assertEquals(2L, response.getPages());
        assertTrue(response.isHasPrevious());
        assertFalse(response.isHasNext());
    }
}
