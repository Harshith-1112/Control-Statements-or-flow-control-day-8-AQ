package assignmentquestionsday7if;

import java.util.Scanner;

public class ParkingFeeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input vehicle type
        System.out.print("Enter the vehicle type (Car, Bike, Truck): ");
        String vehicleType = sc.next();

        // Input arrival and departure times
        System.out.print("Enter the time of arrival (0-23): ");
        int arrival = sc.nextInt();
        System.out.print("Enter the time of departure (0-23): ");
        int departure = sc.nextInt();

        // Calculate parking duration
        int hours;
        if (departure >= arrival) {
            hours = departure - arrival;
        } else {
            // Crossing midnight
            hours = (24 - arrival) + departure;
        }

        // Determine rate per hour
        double ratePerHour = 0;
        if (vehicleType.equalsIgnoreCase("Car")) {
            ratePerHour = 50;
        } else if (vehicleType.equalsIgnoreCase("Bike")) {
            ratePerHour = 30;
        } else if (vehicleType.equalsIgnoreCase("Truck")) {
            ratePerHour = 100;
        } else {
            System.out.println("Invalid vehicle type.");
            sc.close();
            return;
        }

        // Calculate base fee
        double totalFee = ratePerHour * hours;

        // Apply discount for more than 5 hours
        if (hours > 5) {
            totalFee = totalFee * 0.8; // 20% discount
        }

        // Apply surcharge if parked between 18 (6 PM) and 8 (8 AM)
        boolean surchargeApplied = false;
        for (int i = 0; i < hours; i++) {
            int currentHour = (arrival + i) % 24;
            if (currentHour >= 18 || currentHour < 8) {
                surchargeApplied = true;
                break;
            }
        }
        if (surchargeApplied) {
            totalFee = totalFee * 1.5; // 50% surcharge
        }

        System.out.println("Total parking fee: ₹" + totalFee);
        sc.close();
    }
}
