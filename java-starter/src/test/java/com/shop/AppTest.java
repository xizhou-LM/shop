package com.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void greetingIsAShortHello() {
        assertEquals("Hello from the shop Java starter.", App.GREETING);
    }
}
