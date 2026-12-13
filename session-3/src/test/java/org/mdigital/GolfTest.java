package org.mdigital;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GolfTest {
    @Test
    void returnsTheCorrectGolfScore() {
        // Arrange
        int par = 5;
        int strokes = 3;
        String expectedResult = "Eagle";

        // Act
        String result = Golf.scoreFor(par, strokes);

        // Assert
        assertEquals(expectedResult, result);
    }
}
