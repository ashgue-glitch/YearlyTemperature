package yearlytemperature;

import java.util.Scanner;

public class YearlyTemperature {

	public static void main(String[] args) {
		// --------------------------------------------------
        // Variable Declarations
        // --------------------------------------------------
        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        double[] temperatures = {
            30.5, 32.0, 45.2, 55.1,
            65.3, 75.0, 85.4, 83.2,
            72.5, 60.1, 48.0, 35.6
        };

        String userInput;
        double total = 0;
        double yearlyAverage;
        double highest = temperatures[0];
        double lowest = temperatures[0];
        boolean found = false;

        Scanner scanner = new Scanner(System.in);

        // --------------------------------------------------
        // Prompt User
        // --------------------------------------------------
        System.out.print("Enter a month (January-December) or type 'year': ");
        userInput = scanner.nextLine();

        // --------------------------------------------------
        // If user enters "year"
        // --------------------------------------------------
        if (userInput.equalsIgnoreCase("year")) {

            for (int i = 0; i < months.length; i++) {

                System.out.println(months[i] + " - " + temperatures[i]);

                total += temperatures[i];

                if (temperatures[i] > highest) {
                    highest = temperatures[i];
                }

                if (temperatures[i] < lowest) {
                    lowest = temperatures[i];
                }
            }

            yearlyAverage = total / months.length;

            System.out.printf("Yearly Average Temperature: %.2f%n", yearlyAverage);
            System.out.println("Highest Monthly Average: " + highest);
            System.out.println("Lowest Monthly Average: " + lowest);
        }
        else {

            for (int i = 0; i < months.length; i++) {

                if (userInput.equalsIgnoreCase(months[i])) {
                    System.out.println(months[i] + " - " + temperatures[i]);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("Invalid month entered.");
            }
        }

        scanner.close();
    }

	}

