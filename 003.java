import java.util.Scanner;

class Rectangle {
    double length;
    double breadth;

    // Default constructor for standard tabletop (1.2m x 1.0m)
    Rectangle() {
        this.length = 1.2;
        this.breadth = 1.0;
    }

    // Parameterised constructor for custom tabletops
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculateArea() {
        return length * breadth;
    }

    void displayDetails(String label) {
        System.out.printf("%s | Length: %.2f m | Breadth: %.2f m | Area: %.2f sq.m%n",
                label, length, breadth, calculateArea());
    }
}

public class TabletopAreaApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Standard tabletop using default constructor
        Rectangle standardTop = new Rectangle();
        standardTop.displayDetails("Standard Tabletop");

        // Customized tabletop using parameterised constructor
        System.out.print("\nEnter custom tabletop length (in meters): ");
        double customLength = sc.nextDouble();

        System.out.print("Enter custom tabletop breadth (in meters): ");
        double customBreadth = sc.nextDouble();

        Rectangle customTop = new Rectangle(customLength, customBreadth);
        customTop.displayDetails("Custom Tabletop");

        sc.close();
    }
}

// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: Rectangle Class and Constructors
// - double length; double breadth;
//   Instance variables storing the tabletop dimensions in meters.
// - Rectangle()
//   Default constructor that sets standard dimensions: length = 1.2
//   and breadth = 1.0 using the 'this' keyword.
// - Rectangle(double length, double breadth)
//   Parameterised constructor that assigns custom parameters to the
//   instance variables using 'this.length' and 'this.breadth'.

// Block 2: Area Calculation and Display Methods
// - calculateArea()
//   Returns the area (length * breadth) as a double value.
// - displayDetails(String label)
//   Prints the tabletop label, length, breadth, and calculated area
//   using simple %s and %.2f format specifiers.

// Block 3: Main Method and Object Creation
// - Scanner sc = new Scanner(System.in);
//   Creates Scanner object 'sc' to read user input.
// - Rectangle standardTop = new Rectangle();
//   Creates a standard tabletop object and displays its area.
// - Rectangle customTop = new Rectangle(customLength, customBreadth);
//   Reads custom length and breadth from the user, creates a custom
//   Rectangle object, and displays its area.

// Block 4: Resource Cleanup
// - sc.close();
//   Closes the Scanner object cleanly before program exit.
