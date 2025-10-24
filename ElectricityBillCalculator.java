package assignmentquestionsday7if;

import java.util.Scanner;

public class ElectricityBillCalculator {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
        System.out.print("Enter number of units consumed: ");
        int units = scanner.nextInt();

        System.out.print("Are you a senior citizen? (yes/no): ");
        String seniorInput = scanner.next();
        boolean isSenior = seniorInput.equalsIgnoreCase("yes");

        double bill = 0;

        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = 100 * 1.5 + (units - 100) * 2.0;
        } else if (units <= 300) {
            bill = 100 * 1.5 + 100 * 2.0 + (units - 200) * 3.0;
        } else {
            bill = 100 * 1.5 + 100 * 2.0 + 100 * 3.0 + (units - 300) * 5.0;
        }

        if (bill > 1000) {
            bill += bill * 0.10;
        }

        if (isSenior) {
            bill -= bill * 0.05;
        }

        System.out.println("Total Electricity Bill: ₹" + bill);
        scanner.close();

	}

}
