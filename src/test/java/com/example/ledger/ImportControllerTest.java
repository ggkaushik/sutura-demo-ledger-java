package com.example.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ImportControllerTest {
    @Test
    void fingerprintIsSixteenBytes() throws Exception {
        assertEquals(16, ImportController.fingerprint("ACC-1").length);
    }
}
