package assignmentquestionsday7if;

import java.util.Scanner;

public class TrafficLightSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input light state
        System.out.print("Enter traffic light state (Green, Yellow, Red): ");
        String light = sc.next();

        // Input hour in 24-hour format
        System.out.print("Enter hour (0-23): ");
        int hour = sc.nextInt();

        String action = "";

        // Determine action based on light and time
        if (light.equalsIgnoreCase("Green")) {
            action = "Go";
        } else if (light.equalsIgnoreCase("Red")) {
            action = "Stop";
        } else if (light.equalsIgnoreCase("Yellow")) {
            if (hour >= 6 && hour < 18) { // Daytime 6 AM to 6 PM
                action = "Slow";
            } else { // Nighttime
                action = "Stop";
            }
        } else {
            action = "Invalid light state";
        }

        System.out.println(action);
        sc.close();
    }
}
