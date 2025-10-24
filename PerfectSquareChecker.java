package assignmentquestionsday7if;

import java.util.Scanner;

public class PerfectSquareChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        String result;

        // Check for negative number
        if (n < 0) {
            result = "Not Perfect Square";
        } else {
            // Calculate square root and check
            int sqrt = (int) Math.sqrt(n);
            if (sqrt * sqrt == n) {
                result = "Perfect Square";
            } else {
                result = "Not Perfect Square";
            }
        }

        System.out.println(result);
        sc.close();
    }
}
