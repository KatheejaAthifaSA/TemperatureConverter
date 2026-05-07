package com.temperature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureTest {

    @Test
    public void testCelsiusToFahrenheit() {
        Temperature t = new Temperature();
        assertEquals(98.6,
                t.celsiusToFahrenheit(37),
                0.1);
    }

    @Test
    public void testFahrenheitToCelsius() {
        Temperature t = new Temperature();
        assertEquals(25,
                t.fahrenheitToCelsius(77),
                0.1);
    }
}