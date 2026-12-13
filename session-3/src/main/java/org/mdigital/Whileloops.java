package org.mdigital;

public class Whileloops {
    static void main() {
        int i = 0;
        while (i < 10) {
            System.out.println(i);
            i++;
        }

        double growthRate = 0.04;
        double population = 800;
        int year = 0;
        int yearsUntilLimit = yearsUntilPopulationExceeds(population, growthRate, 1200);

        while (year < yearsUntilLimit) {
            population *= 1 + growthRate;
            System.out.println("Year: " + year + " Population: " + population);
            year++;
        }

        System.out.println("Population first goes over 1200 after " + year + " years");
        System.out.println("Population is: " + population);
    }

    static int yearsUntilPopulationExceeds(double population, double growthRate, double limit) {
        int years = 0;
        while (population <= limit) {
            population *= 1 + growthRate;
            years++;
        }
        return years;
    }
}
