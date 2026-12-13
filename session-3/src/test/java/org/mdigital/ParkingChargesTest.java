package org.mdigital;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParkingChargesTest {
    @Test
    void returnsTheChargeForSevenHours() {
        // Arrange
        int hours = 7;
        String expectedResult = "Cost: £350";

        // Act
        String result = ParkingCharges.costForHours(hours);

        // Assert
        assertEquals(expectedResult, result);
    }
}
