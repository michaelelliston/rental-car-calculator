package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        String input;
        String pickupDate;
        int rentalDays;
        int tollTag;
        int addGPS;
        int roadsideAssistance;
        int currentAge;
        double basePrice = 29.99;
        double finalCost = 0.00;
        double optionalCosts = 0.00;

        System.out.print("Please enter the pickup date for your rental (MM/DD/YY): ");
        pickupDate = myScanner.nextLine();

        System.out.println("How many days would you like to rent the car for?: ");
        input = myScanner.nextLine();
        rentalDays = Integer.parseInt(input);

        System.out.println("Would you like to have an electronic toll tag for an extra $3.95 per day?\n1. Yes\n2. No");
        input = myScanner.nextLine();
        tollTag = Integer.parseInt(input);

        System.out.println("Would you like to have a GPS for an extra $2.95 per day?\n1. Yes\n2. No");
        input = myScanner.nextLine();
        addGPS = Integer.parseInt(input);

        System.out.println("Would you like to have roadside assistance for an extra $3.95 per day?\n1. Yes\n2. No");
        input = myScanner.nextLine();
        roadsideAssistance = Integer.parseInt(input);

        System.out.println("Please enter your current age: ");
        input = myScanner.nextLine();
        currentAge = Integer.parseInt(input);

        if (tollTag == 1) {
            optionalCosts = (optionalCosts + 3.95);
        }
        if (addGPS == 1) {
            optionalCosts = (optionalCosts + 2.95);
        }
        if (roadsideAssistance == 1) {
            optionalCosts = (optionalCosts + 3.95);
        }
        if (currentAge < 25) {
            basePrice = (basePrice + (basePrice * .30));
        }
        finalCost = (basePrice + optionalCosts) * rentalDays;

        System.out.printf("Thank you! Your final price is: $%.2f", finalCost);


    }
}
