package assignmentquestionsday7if;

import java.util.Scanner;

public class ShoppingCartCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input total amount
        System.out.print("Enter total shopping amount: ₹");
        double totalAmount = scanner.nextDouble();

        // Check for festival season
        System.out.print("Is it festival season? (yes/no): ");
        String festivalInput = scanner.next();
        boolean isFestival = festivalInput.equalsIgnoreCase("yes");

        // Check for premium membership
        System.out.print("Do you have premium membership? (yes/no): ");
        String premiumInput = scanner.next();
        boolean isPremium = premiumInput.equalsIgnoreCase("yes");

        // Initialize discounts
        double amountDiscount = 0;
        double festivalDiscount = 0;
        double premiumDiscount = 0;

        // Calculate amount-based discount using if-else
        if (totalAmount >= 10000) {
            amountDiscount = totalAmount * 0.20;
        } else if (totalAmount >= 5000) {
            amountDiscount = totalAmount * 0.10;
        } else {
            amountDiscount = 0;
        }

        // Festival discount
        if (isFestival) {
            festivalDiscount = (totalAmount - amountDiscount) * 0.05;
        }

        // Premium membership discount
        if (isPremium) {
            premiumDiscount = 200;
        }

        // Total discounts
        double totalDiscount = amountDiscount + festivalDiscount + premiumDiscount;

        // Final payable amount
        double finalAmount = totalAmount - totalDiscount;

        // Display results
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Amount-based Discount: ₹" + amountDiscount);
        System.out.println("Festival Discount: ₹" + festivalDiscount);
        System.out.println("Premium Membership Discount: ₹" + premiumDiscount);
        System.out.println("Final Payable Amount: ₹" + finalAmount);

        scanner.close();
    }
}
