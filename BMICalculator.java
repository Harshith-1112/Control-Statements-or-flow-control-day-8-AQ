package assignmentquestionsday7if;

import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input weight and height
        System.out.print("Enter weight (kg): ");
        double weight = sc.nextDouble();
        System.out.print("Enter height (m): ");
        double height = sc.nextDouble();

        // Calculate BMI
        double bmi = weight / (height * height);

        // Round BMI to 2 decimal places
        bmi = Math.round(bmi * 100.0) / 100.0;

        // Determine BMI category using nested if-else
        String category;
        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25.0) { // 18.5 ≤ bmi < 25
            category = "Normal";
        } else if (bmi < 30.0) { // 25 ≤ bmi < 30
            category = "Overweight";
        } else { // bmi ≥ 30
            category = "Obese";
        }

        // Display results
        System.out.println("BMI: " + bmi);
        System.out.println("Category: " + category);

        sc.close();
    }
}
