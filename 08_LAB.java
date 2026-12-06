import java.util.Scanner;
enum Semester {
    S1, S2, S3, S4, S5, S6, S7, S8
}

enum Department {
    CSE, AIML, ECE, EEE, ME, CIVIL
}

enum ExamType {
    INTERNAL, EXTERNAL, ASSIGNMENT, LAB
}

enum Grade {
    O, A_PLUS, A, B_PLUS, B, C, F
}

public class InstitutionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("AVAILABLE SEMESTERS:");
        for (Semester s : Semester.values()) {
            System.out.println(s);
        }

        System.out.println("\nAVAILABLE DEPARTMENTS:");
        for (Department d : Department.values()) {
            System.out.println(d);
        }

        System.out.println("\nEXAMINATION TYPES:");
        for (ExamType e : ExamType.values()) {
            System.out.println(e);
        }

        System.out.println("\nAVAILABLE GRADES:");
        for (Grade g : Grade.values()) {
            System.out.println(g);
        }

        System.out.print("\nEnter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter semester (S1-S8): ");
        Semester semester =
            Semester.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Enter department (CSE, AIML, ECE, EEE, ME, CIVIL): ");
        Department dept =
            Department.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Enter examination type: ");
        ExamType exam =
            ExamType.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Enter marks: ");
        String markString = sc.nextLine();

        double marks = Double.parseDouble(markString);

        int roundedMarks = (int) Math.round(marks);

        String result = String.valueOf(roundedMarks);

        Grade grade;
        if (roundedMarks >= 90)
            grade = Grade.O;
        else if (roundedMarks >= 80)
            grade = Grade.A_PLUS;
        else if (roundedMarks >= 70)
            grade = Grade.A;
        else if (roundedMarks >= 60)
            grade = Grade.B_PLUS;
        else if (roundedMarks >= 50)
            grade = Grade.B;
        else if (roundedMarks >= 40)
            grade = Grade.C;
        else
            grade = Grade.F;

        System.out.println("\n----- STUDENT DETAILS -----");

        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
        System.out.println("Department: " + dept);
        System.out.println("Examination: " + exam);

        System.out.println("Original Marks: " + marks);
        System.out.println("Rounded Marks: " + roundedMarks);
        System.out.println("Marks as String: " + result);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}

// ================================================================================
// 1. LINE-BY-LINE EXPLANATION
// ================================================================================

// import java.util.Scanner;
//   -> Imports Scanner utility class from java.util for reading user console input.
// -------------------------------------------------------
// enum Semester {
//   -> Declares enum type Semester to represent fixed semester constants.
// -------------------------------------------------------
//     S1, S2, S3, S4, S5, S6, S7, S8
//   -> Enum constants representing semesters S1 through S8.
// -------------------------------------------------------
// }
//   -> Closes enum Semester declaration.
// -------------------------------------------------------
// enum Department {
//   -> Declares enum type Department to represent fixed academic departments.
// -------------------------------------------------------
//     CSE, AIML, ECE, EEE, ME, CIVIL
//   -> Enum constants for Computer Science, AI & ML, ECE, EEE, Mechanical, and Civil.
// -------------------------------------------------------
// }
//   -> Closes enum Department declaration.
// -------------------------------------------------------
// enum ExamType {
//   -> Declares enum type ExamType to represent fixed examination categories.
// -------------------------------------------------------
//     INTERNAL, EXTERNAL, ASSIGNMENT, LAB
//   -> Enum constants for internal, external, assignment, and lab evaluations.
// -------------------------------------------------------
// }
//   -> Closes enum ExamType declaration.
// -------------------------------------------------------
// enum Grade {
//   -> Declares enum type Grade to represent fixed letter/credit grade constants.
// -------------------------------------------------------
//     O, A_PLUS, A, B_PLUS, B, C, F
//   -> Enum constants for grades O, A_PLUS, A, B_PLUS, B, C, and F.
// -------------------------------------------------------
// }
//   -> Closes enum Grade declaration.
// -------------------------------------------------------
// public class InstitutionApp {
//   -> Declares public class InstitutionApp containing the main entry point.
// -------------------------------------------------------
//     public static void main(String[] args) {
//   -> Main method where Java application execution starts.
// -------------------------------------------------------
//         Scanner sc = new Scanner(System.in);
//   -> Creates Scanner instance sc reading from standard input System.in.
// -------------------------------------------------------
//         System.out.println("AVAILABLE SEMESTERS:");
//   -> Prints header label for available semesters.
// -------------------------------------------------------
//         for (Semester s : Semester.values()) {
//   -> Enhanced for-each loop iterating over all constants in Semester enum.
// -------------------------------------------------------
//             System.out.println(s);
//   -> Prints current Semester constant s.
// -------------------------------------------------------
//         }
//   -> Closes Semester display loop.
// -------------------------------------------------------
//         System.out.println("\nAVAILABLE DEPARTMENTS:");
//   -> Prints header label for available departments after a blank line.
// -------------------------------------------------------
//         for (Department d : Department.values()) {
//   -> Enhanced for-each loop iterating over all constants in Department enum.
// -------------------------------------------------------
//             System.out.println(d);
//   -> Prints current Department constant d.
// -------------------------------------------------------
//         }
//   -> Closes Department display loop.
// -------------------------------------------------------
//         System.out.println("\nEXAMINATION TYPES:");
//   -> Prints header label for examination types after a blank line.
// -------------------------------------------------------
//         for (ExamType e : ExamType.values()) {
//   -> Enhanced for-each loop iterating over all constants in ExamType enum.
// -------------------------------------------------------
//             System.out.println(e);
//   -> Prints current ExamType constant e.
// -------------------------------------------------------
//         }
//   -> Closes ExamType display loop.
// -------------------------------------------------------
//         System.out.println("\nAVAILABLE GRADES:");
//   -> Prints header label for available grades after a blank line.
// -------------------------------------------------------
//         for (Grade g : Grade.values()) {
//   -> Enhanced for-each loop iterating over all constants in Grade enum.
// -------------------------------------------------------
//             System.out.println(g);
//   -> Prints current Grade constant g.
// -------------------------------------------------------
//         }
//   -> Closes Grade display loop.
// -------------------------------------------------------
//         System.out.print("\nEnter student name: ");
//   -> Prompts user to enter student's name.
// -------------------------------------------------------
//         String name = sc.nextLine();
//   -> Reads full line input for student name into String variable name.
// -------------------------------------------------------
//         System.out.print("Enter semester (S1-S8): ");
//   -> Prompts user to enter semester code.
// -------------------------------------------------------
//         Semester semester =
//   -> Declares Semester enum variable semester.
// -------------------------------------------------------
//             Semester.valueOf(sc.nextLine().toUpperCase());
//   -> Converts input text to uppercase and parses it into matching Semester enum constant.
// -------------------------------------------------------
//         System.out.print("Enter department (CSE, AIML, ECE, EEE, ME, CIVIL): ");
//   -> Prompts user to enter department code.
// -------------------------------------------------------
//         Department dept =
//   -> Declares Department enum variable dept.
// -------------------------------------------------------
//             Department.valueOf(sc.nextLine().toUpperCase());
//   -> Converts input text to uppercase and parses it into matching Department enum constant.
// -------------------------------------------------------
//         System.out.print("Enter examination type: ");
//   -> Prompts user to enter examination type.
// -------------------------------------------------------
//         ExamType exam =
//   -> Declares ExamType enum variable exam.
// -------------------------------------------------------
//             ExamType.valueOf(sc.nextLine().toUpperCase());
//   -> Converts input text to uppercase and parses it into matching ExamType enum constant.
// -------------------------------------------------------
//         System.out.print("Enter marks: ");
//   -> Prompts user to enter marks as text.
// -------------------------------------------------------
//         String markString = sc.nextLine();
//   -> Reads marks input as a String into markString.
// -------------------------------------------------------
//         double marks = Double.parseDouble(markString);
//   -> Parses markString from String to primitive double marks.
// -------------------------------------------------------
//         int roundedMarks = (int) Math.round(marks);
//   -> Rounds double marks to nearest long via Math.round() and casts to int roundedMarks.
// -------------------------------------------------------
//         String result = String.valueOf(roundedMarks);
//   -> Converts roundedMarks from int back to String result.
// -------------------------------------------------------
//         Grade grade;
//   -> Declares Grade enum variable grade to hold assigned grade.
// -------------------------------------------------------
//         if (roundedMarks >= 90)
//   -> Checks if roundedMarks is 90 or above.
// -------------------------------------------------------
//             grade = Grade.O;
//   -> Assigns Grade.O for marks >= 90.
// -------------------------------------------------------
//         else if (roundedMarks >= 80)
//   -> Checks if roundedMarks is between 80 and 89.
// -------------------------------------------------------
//             grade = Grade.A_PLUS;
//   -> Assigns Grade.A_PLUS for marks >= 80.
// -------------------------------------------------------
//         else if (roundedMarks >= 70)
//   -> Checks if roundedMarks is between 70 and 79.
// -------------------------------------------------------
//             grade = Grade.A;
//   -> Assigns Grade.A for marks >= 70.
// -------------------------------------------------------
//         else if (roundedMarks >= 60)
//   -> Checks if roundedMarks is between 60 and 69.
// -------------------------------------------------------
//             grade = Grade.B_PLUS;
//   -> Assigns Grade.B_PLUS for marks >= 60.
// -------------------------------------------------------
//         else if (roundedMarks >= 50)
//   -> Checks if roundedMarks is between 50 and 59.
// -------------------------------------------------------
//             grade = Grade.B;
//   -> Assigns Grade.B for marks >= 50.
// -------------------------------------------------------
//         else if (roundedMarks >= 40)
//   -> Checks if roundedMarks is between 40 and 49.
// -------------------------------------------------------
//             grade = Grade.C;
//   -> Assigns Grade.C for marks >= 40.
// -------------------------------------------------------
//         else
//   -> Executes when roundedMarks is below 40.
// -------------------------------------------------------
//             grade = Grade.F;
//   -> Assigns Grade.F for marks < 40.
// -------------------------------------------------------
//         System.out.println("\n----- STUDENT DETAILS -----");
//   -> Prints formatted section header for student summary output.
// -------------------------------------------------------
//         System.out.println("Name: " + name);
//   -> Prints student name.
// -------------------------------------------------------
//         System.out.println("Semester: " + semester);
//   -> Prints selected Semester enum value.
// -------------------------------------------------------
//         System.out.println("Department: " + dept);
//   -> Prints selected Department enum value.
// -------------------------------------------------------
//         System.out.println("Examination: " + exam);
//   -> Prints selected ExamType enum value.
// -------------------------------------------------------
//         System.out.println("Original Marks: " + marks);
//   -> Prints marks parsed as double.
// -------------------------------------------------------
//         System.out.println("Rounded Marks: " + roundedMarks);
//   -> Prints rounded integer marks.
// -------------------------------------------------------
//         System.out.println("Marks as String: " + result);
//   -> Prints rounded marks converted back to String.
// -------------------------------------------------------
//         System.out.println("Grade: " + grade);
//   -> Prints computed Grade enum constant.
// -------------------------------------------------------
//         sc.close();
//   -> Closes Scanner resource to prevent resource leaks.
// -------------------------------------------------------
//     }
//   -> Closes main method.
// -------------------------------------------------------
// }
//   -> Closes InstitutionApp class.
// -------------------------------------------------------

// ================================================================================
// 2. SUMMARY
// ================================================================================
//
// This Java console application (`InstitutionApp`) models fixed institutional
// categories using four `enum` types (`Semester`, `Department`, `ExamType`,
// `Grade`) and demonstrates multi-step type conversions on student marks:
//
// - Fixed Categories via Enums: Lists all values of `Semester` (`S1`..`S8`),
//   `Department` (`CSE`..`CIVIL`), `ExamType` (`INTERNAL`..`LAB`), and `Grade`
//   (`O`..`F`) using `.values()`, and parses case-insensitive user input using
//   `Enum.valueOf(sc.nextLine().toUpperCase())`.
// - Marks Data Type Conversions:
//   * `String` -> `double`: `Double.parseDouble(markString)`
//   * `double` -> `int`: `(int) Math.round(marks)`
//   * `int` -> `String`: `String.valueOf(roundedMarks)`
// - Grade Mapping: Assigns `Grade.O` (>=90), `A_PLUS` (>=80), `A` (>=70),
//   `B_PLUS` (>=60), `B` (>=50), `C` (>=40), or `F` (<40) based on `roundedMarks`.
// - Output & Cleanup: Prints all student attributes, converted mark representations,
//   and assigned grade, then closes the `Scanner`.

// ================================================================================
// 3. STEP-BY-STEP ITERATION WITH VISUAL BOXES
// ================================================================================
//
// Sample Input:
//   name       = "Neha"
//   semester   = "s4"    -> Semester.S4
//   dept       = "aiml"  -> Department.AIML
//   exam       = "lab"   -> ExamType.LAB
//   markString = "87.6"
//
// --------------------------------------------------------------------------------
// STEP 1: Display Fixed Enum Options & Read Student Details
// --------------------------------------------------------------------------------
// - Prints values of Semester, Department, ExamType, and Grade via .values().
// - Reads inputs:
//     name     = "Neha"
//     semester = Semester.valueOf("S4")   -> Semester.S4
//     dept     = Department.valueOf("AIML") -> Department.AIML
//     exam     = ExamType.valueOf("LAB")    -> ExamType.LAB
// Vars: name="Neha" | semester=S4 | dept=AIML | exam=LAB | markString="87.6"
//
// +------------------------------------------------------------------------+
// | Student Record Setup                                                   |
// | Name: Neha | Semester: S4 | Dept: AIML | Exam: LAB                   |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 2: Type Conversions on markString = "87.6"
// --------------------------------------------------------------------------------
// - String -> double : Double.parseDouble("87.6")   -> marks = 87.6
// - double -> int    : (int) Math.round(87.6)       -> roundedMarks = 88
// - int -> String    : String.valueOf(88)           -> result = "88"
// Vars: markString="87.6" | marks=87.6 | roundedMarks=88 | result="88"
//
// +------------------------------------------------------------------------+
// | Conversion Pipeline:                                                   |
// | [ "87.6" (String) ] --> [ 87.6 (double) ] --> [ 88 (int) ] --> [ "88" (String) ] |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 3: Grade Assignment (roundedMarks = 88)
// --------------------------------------------------------------------------------
// - 88 >= 90 is false; 88 >= 80 is true -> grade = Grade.A_PLUS.
// Vars: roundedMarks=88 | grade=A_PLUS
//
// +------------------------------------------------------------------------+
// | Rounded Marks: 88  -->  Assigned Grade: A_PLUS                         |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 4: Display Final Student Details & Close Scanner
// --------------------------------------------------------------------------------
// - Prints all fields, mark conversions, and Grade.A_PLUS; calls sc.close().
//
// +------------------------------------------------------------------------+
// | ----- STUDENT DETAILS -----                                            |
// | Name: Neha | Semester: S4 | Dept: AIML | Exam: LAB                   |
// | Original Marks: 87.6 | Rounded Marks: 88 | Marks as String: "88"     |
// | Grade: A_PLUS                                                          |
// +------------------------------------------------------------------------+
