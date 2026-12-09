import java.util.Scanner;

public class VehicleDistanceTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first trip distance (integer): ");
        int trip1Distance = sc.nextInt();

        System.out.print("Enter second trip distance (double): ");
        double trip2Distance = sc.nextDouble();

        // Implicit type promotion: int (trip1Distance) is promoted to double before adding
        double totalBeforeCasting = trip1Distance + trip2Distance;

        // Explicit type casting: double is narrowed to int (fractional part is truncated)
        int finalDistanceAfterCasting = (int) totalBeforeCasting;

        System.out.println("\n--- Vehicle Distance Report ---");
        System.out.printf("First Trip Distance: %d%n", trip1Distance);
        System.out.printf("Second Trip Distance: %.2f%n", trip2Distance);
        System.out.printf("Total Distance (Before Casting): %.2f%n", totalBeforeCasting);
        System.out.printf("Final Distance (After Casting): %d%n", finalDistanceAfterCasting);

        sc.close();
    }
}

// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: Import and Class Setup
// - import java.util.Scanner;
//   Imports Scanner so the program can read user input from the keyboard.
// - public class VehicleDistanceTracker
//   Declares the class (save file as VehicleDistanceTracker.java).
// - public static void main(String[] args)
//   Entry point where Java starts running the program.

// Block 2: Input for Two Trips
// - Scanner sc = new Scanner(System.in);
//   Creates the Scanner object named sc to read keyboard input.
// - int trip1Distance = sc.nextInt();
//   Reads the first trip distance as a whole number (int).
// - double trip2Distance = sc.nextDouble();
//   Reads the second trip distance as a decimal number (double).

// Block 3: Implicit Promotion and Explicit Casting
// - double totalBeforeCasting = trip1Distance + trip2Distance;
//   Java automatically promotes int to double (implicit type promotion)
//   during addition and stores the exact decimal total.
// - int finalDistanceAfterCasting = (int) totalBeforeCasting;
//   Explicitly casts the double total to int, dropping any decimal fraction.

// Block 4: Display Report and Cleanup
// - System.out.printf(...);
//   Prints individual trip distances, total before casting (%.2f),
//   and final whole-number distance after casting (%d).
// - sc.close();
//   Closes the Scanner stream cleanly before exiting main.
