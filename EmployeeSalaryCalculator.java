package assignmentquestionsday7if;

import java.util.Scanner;

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input years of experience
        System.out.print("Enter years of experience: ");
        int years = sc.nextInt();

        // Input performance score
        System.out.print("Enter performance score (0-10): ");
        int performanceScore = sc.nextInt();

        // Determine base salary based on experience
        double salary = 0;
        if (years < 2) {
            salary = 30000;
        } else if (years <= 5) {
            salary = 50000;
        } else {
            salary = 70000;
        }

        // Calculate bonus if performance score >= 8
        double bonus = 0;
        if (performanceScore >= 8) {
            bonus = salary * 0.10;
        }

        double totalSalary = salary + bonus;

        // Display results
        System.out.println("Base Salary: ₹" + salary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Total Salary: ₹" + totalSalary);

        sc.close();
    }
}

