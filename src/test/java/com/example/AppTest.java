package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testAddition() {
        // We call App.add because they are in the same package
        assertEquals(5, App.add(2, 3));
    }

    @Test
    void testSubtraction() {
        // Another simple check
        assertEquals(10, App.add(20, -10));
    }
}