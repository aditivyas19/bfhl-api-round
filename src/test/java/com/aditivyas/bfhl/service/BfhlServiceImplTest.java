package com.aditivyas.bfhl.service;

import com.aditivyas.bfhl.dto.BfhlRequest;
import com.aditivyas.bfhl.dto.BfhlResponse;
import com.aditivyas.bfhl.exception.InvalidInputException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BfhlServiceImplTest {

    private final BfhlService service = new BfhlServiceImpl();

    @Test
    void shouldProcessMixedInputCorrectly() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("a", "1", "334", "4", "R", "$"));

        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("aditi_vyas_25012005", response.getUserId());
        assertEquals("aditivyas231009@acropolis.in", response.getEmail());
        assertEquals("0827IT231010", response.getRollNumber());
        assertEquals(List.of("1"), response.getOddNumbers());
        assertEquals(List.of("334", "4"), response.getEvenNumbers());
        assertEquals(List.of("A", "R"), response.getAlphabets());
        assertEquals(List.of("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void shouldCreateConcatStringWithAlternatingCaps() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("a", "b", "c", "d"));

        BfhlResponse response = service.processData(request);

        assertEquals("DcBa", response.getConcatString());
        assertEquals(List.of("A", "B", "C", "D"), response.getAlphabets());
    }

    @Test
    void shouldPutNonAlphabetAndNonNumberValuesInSpecialCharacters() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of("ab12", "@", "hello!", "10"));

        BfhlResponse response = service.processData(request);

        assertEquals(List.of("ab12", "@", "hello!"), response.getSpecialCharacters());
        assertEquals(List.of("10"), response.getEvenNumbers());
        assertEquals("10", response.getSum());
    }

    @Test
    void shouldRejectNullData() {
        BfhlRequest request = new BfhlRequest();

        assertThrows(InvalidInputException.class, () -> service.processData(request));
    }
}
