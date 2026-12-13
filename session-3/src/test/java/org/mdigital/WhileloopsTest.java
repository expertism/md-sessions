package org.mdigital;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WhileloopsTest {
    @Test
    void returnsHowManyYearsUntilPopulationExceeds1200() {
        // Arrange
        double initialPopulation = 800;
        double growthRate = 0.04;
        double populationLimit = 1200;
        int expectedResult = 11;

        // Act
        int result = Whileloops.yearsUntilPopulationExceeds(initialPopulation, growthRate, populationLimit);

        // Assert
        assertEquals(expectedResult, result);
    }
}
