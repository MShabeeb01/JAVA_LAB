import java.util.Scanner;

public class StudentMarksAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int students = 5;
        int subjects = 4;
        int[][] marks = new int[students][subjects];

        // Take input for 5 students and 4 subjects
        for (int i = 0; i < students; i++) {
            System.out.println("Enter marks for Student " + (i + 1) + ":");
            for (int j = 0; j < subjects; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                marks[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\n--- Examination Result ---");

        // Calculate total, average, and grade
        for (int i = 0; i < students; i++) {
            int total = 0;

            for (int j = 0; j < subjects; j++) {
                total += marks[i][j];
            }

            double average = (double) total / subjects;
            char grade;

            if (average >= 90) {
                grade = 'A';
            } else if (average >= 75) {
                grade = 'B';
            } else if (average >= 60) {
                grade = 'C';
            } else if (average >= 50) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.printf("Student %d | Total: %d | Average: %.2f | Grade: %s%n",
                    (i + 1), total, average, grade);
        }

        scanner.close();
    }
}


// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: Import and Class Setup
// - import java.util.Scanner;
//   Imports Scanner so the program can read keyboard input.
// - public class StudentMarksCalculator
//   Defines the class name (save file as StudentMarksCalculator.java).
// - public static void main(String[] args)
//   Starting point where Java begins running the program.

// Block 2: Variables and 2D Array
// - int students = 5;
//   Sets the number of rows (5 students).
// - int subjects = 4;
//   Sets the number of columns (4 subjects).
// - int[][] marks = new int[students][subjects];
//   Creates a 5 x 4 table of integers, all starting at 0.

// Block 3: Input Loop (Nested for Loops)
// - Outer loop (i from 0 to 4):
//   Moves student by student. Prints (i + 1) so output shows Student 1 to 5.
// - Inner loop (j from 0 to 3):
//   Asks for each subject mark (j + 1 shows Subject 1 to 4)
//   and saves it into marks[i][j].

// Block 4: Total, Average, Grade, and Print
// - int total = 0;
//   Resets the sum to 0 at the start of each new student.
// - total += marks[i][j];
//   Adds all 4 subject marks for student i into total.
// - double average = (double) total / subjects;
//   Converts total to double before dividing so decimals are kept.
// - if / else if / else:
//   Checks average from top (90+) to bottom (below 50) to pick the grade.
// - System.out.printf(...);
//   Prints student number (%d), total (%d), average (%.2f), and grade (%s).

// Block 5: Close Scanner
// - scanner.close();
//   Closes the input stream cleanly at the end of main.
