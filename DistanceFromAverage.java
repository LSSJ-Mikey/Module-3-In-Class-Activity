import java.util.Scanner;

public class DistanceFromAverage {

    // Method to compute the sum of all entered values
    public static double computeSum(double[] values, int count) {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum = sum + values[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int MAX = 15;
        final double SENTINEL = 99999;

        double[] values = new double[MAX];
        int count = 0;

        System.out.println("=== Distance From Average ===");
        System.out.println("Enter up to " + MAX + " double values.");
        System.out.println("Type " + (int)SENTINEL + " to stop.\n");

        // TODO 1: Loop while count < MAX
        // - prompt user each time
        // - read double
        // - if value == SENTINEL -> stop loop
        // - else store and increment count
        while (count < MAX) {
            System.out.print("Enter value " + (count + 1) + ": ");
            double userValue = input.nextDouble();

            // Simple condition: check if user entered the sentinel to stop
            if (userValue == SENTINEL) {
                break; // exit the loop early
            }

            // Store the value and move to the next slot
            values[count] = userValue;
            count++;
        }

        // TODO 2: If count == 0, print error and exit
        if (count == 0) {
            System.out.println("\nError: No numbers entered.");
            input.close();
            return; // exit main early, nothing left to do
        }

        // TODO 3: Compute average using our method (function call)
        double sum = computeSum(values, count);
        double average = sum / count;

        // TODO 4: Display count, average, and each value's distance from average
        System.out.println("\n--- Results ---");
        System.out.println("Count   : " + count);
        System.out.printf("Average : %.2f%n", average);
        System.out.println();

        // Loop through only the values that were actually entered
        System.out.println("Value       Distance from Average");
        System.out.println("-----       ---------------------");
        for (int i = 0; i < count; i++) {
            double distance = values[i] - average;

            // Compound condition: label the distance as above, below, or at average
            String label;
            if (distance > 0) {
                label = "above average";
            } else if (distance < 0) {
                label = "below average";
            } else {
                label = "at average";
            }

            System.out.printf("%-10.2f  %+.2f  (%s)%n", values[i], distance, label);
        }

        input.close();
    }
}