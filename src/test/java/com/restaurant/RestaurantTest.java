package com.restaurant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {

    @Test
    void shouldCalculateTotalCorrectly() {
        Restaurant restaurant = new Restaurant();

        double result = restaurant.calculateTotal(150, 2);

        assertEquals(300.0, result);
    }

    @Test
    void shouldReturnRestaurantName() {
        Restaurant restaurant = new Restaurant();

        assertEquals("Food Paradise", restaurant.getRestaurantName());
    }

    @Test
    void shouldRejectNegativePrice() {
        Restaurant restaurant = new Restaurant();

        assertThrows(
            IllegalArgumentException.class,
            () -> restaurant.calculateTotal(-100, 2)
        );
    }
}
