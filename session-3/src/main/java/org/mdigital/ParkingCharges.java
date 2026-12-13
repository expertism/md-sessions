package org.mdigital;
import java.util.Scanner;

public class ParkingCharges {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your hour: ");
        String userHour = scanner.nextLine();

        try {
            int userInput = Integer.parseInt(userHour);
            String cost = costForHours(userInput);
            if (!cost.isEmpty()) {
                System.out.println(cost);
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid whole number.");
        }

        scanner.close();
    }

    static String costForHours(int hours) {
        if (hours > 0 && hours <= 5) {
            return "Cost: £300";
        } else if (hours > 5 && hours <= 10) {
            return "Cost: £350";
        } else if (hours > 10 && hours <= 15) {
            return "Cost: £500";
        } else if (hours > 15 && hours <= 20) {
            return "Cost: £700";
        } else if (hours > 20) {
            return "Cost: £400";
        }
        return "";
    }
}
