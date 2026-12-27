package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void addTwoAndThreeReturnsFive() {
        double a = 2, b = 3;
        double result = a + b;
        assertEquals(5.0, result);
    }
}