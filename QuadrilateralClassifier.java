package assignmentquestionsday7if;

import java.util.Scanner;

public class QuadrilateralClassifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input four sides
        System.out.print("Enter four side lengths (a b c d): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        String type;

        // Check type of quadrilateral
        if (a == b && b == c && c == d) {
            type = "Square";
        } else if (a == c && b == d) {
            type = "Rectangle";
        } else {
            type = "Other";
        }

        System.out.println(type);
        sc.close();
    }
}
