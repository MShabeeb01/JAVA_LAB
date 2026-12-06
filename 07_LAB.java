import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CollegeUtility extends JFrame implements ActionListener {

    JLabel l1, l2, result;
    JTextField t1, t2;
    JButton grade, attendance, fee, convert, clear;

    CollegeUtility() {

        setTitle("College Utility Application");
        setSize(680, 420);
        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel heading = new JLabel("COLLEGE UTILITY APPLICATION");
        heading.setHorizontalAlignment(JLabel.CENTER);

        l1 = new JLabel("Enter First Value (Marks out of 100 / Attended Classes / Total Fee / Celsius):");
        l2 = new JLabel("Enter Second Value (Total Classes / Paid Fee):");

        t1 = new JTextField();
        t2 = new JTextField();

        grade = new JButton("Grade Calculation");
        attendance = new JButton("Attendance Calculation");
        fee = new JButton("Fee Calculation");
        convert = new JButton("Unit Conversion");
        clear = new JButton("Clear");

        result = new JLabel("Result will be displayed here");

        grade.addActionListener(this);
        attendance.addActionListener(this);
        fee.addActionListener(this);
        convert.addActionListener(this);
        clear.addActionListener(this);

        add(heading);
        add(new JLabel(""));

        add(l1);
        add(t1);

        add(l2);
        add(t2);

        add(grade);
        add(attendance);

        add(fee);
        add(convert);

        add(clear);
        add(result);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == grade) {

                double marks = Double.parseDouble(t1.getText());

                if (marks < 0 || marks > 100) {
                    result.setText("Invalid Marks! (Enter 0-100)");
                } else {
                    String g;

                    if (marks >= 90)
                        g = "A+";
                    else if (marks >= 80)
                        g = "A";
                    else if (marks >= 70)
                        g = "B";
                    else if (marks >= 60)
                        g = "C";
                    else if (marks >= 50)
                        g = "D";
                    else
                        g = "F";

                    result.setText(String.format("Marks: %.2f/100 | Grade: %s", marks, g));
                }
            }

            else if (e.getSource() == attendance) {

                double attended = Double.parseDouble(t1.getText());
                double total = Double.parseDouble(t2.getText());

                if (total <= 0 || attended < 0 || attended > total) {
                    result.setText("Invalid Attendance Details!");
                } else {
                    double percentage = (attended / total) * 100;
                    result.setText(String.format(
                        "Attendance: %.2f%%", percentage));
                }
            }

            else if (e.getSource() == fee) {

                double totalFee = Double.parseDouble(t1.getText());
                double paid = Double.parseDouble(t2.getText());

                if (totalFee < 0 || paid < 0 || paid > totalFee) {
                    result.setText("Invalid Fee Details!");
                } else {
                    double balance = totalFee - paid;
                    result.setText("Remaining Fee: Rs. " + balance);
                }
            }

            else if (e.getSource() == convert) {

                double celsius = Double.parseDouble(t1.getText());

                double fahrenheit = (celsius * 9 / 5) + 32;

                result.setText(String.format(
                    "Temperature: %.2f Fahrenheit", fahrenheit));
            }

            else if (e.getSource() == clear) {

                t1.setText("");
                t2.setText("");
                result.setText("Result will be displayed here");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter valid numeric values!");
        }
    }

    public static void main(String[] args) {

        new CollegeUtility();
    }
}

// ================================================================================
// 1. LINE-BY-LINE EXPLANATION
// ================================================================================

// import javax.swing.*;
//   -> Imports Swing GUI components (JFrame, JLabel, JTextField, JButton, JOptionPane).
// -------------------------------------------------------
// import java.awt.*;
//   -> Imports AWT layout manager classes such as GridLayout.
// -------------------------------------------------------
// import java.awt.event.*;
//   -> Imports AWT event handling classes and ActionListener interface.
// -------------------------------------------------------
// public class CollegeUtility extends JFrame implements ActionListener {
//   -> Declares public class CollegeUtility extending JFrame and implementing ActionListener for button clicks.
// -------------------------------------------------------
//     JLabel l1, l2, l3, result;
//   -> Declares input prompt labels l1, l2, l3 and output display label result.
// -------------------------------------------------------
//     JTextField t1, t2, t3;
//   -> Declares three text fields for entering numeric inputs.
// -------------------------------------------------------
//     JButton grade, attendance, fee, convert, clear;
//   -> Declares five action buttons for grade, attendance, fee, unit conversion, and clearing fields.
// -------------------------------------------------------
//     CollegeUtility() {
//   -> Constructor that builds the Swing window, initializes components, attaches listeners, and shows UI.
// -------------------------------------------------------
//         setTitle("College Utility Application");
//   -> Sets title text on the application window title bar.
// -------------------------------------------------------
//         setSize(500, 450);
//   -> Sets window size to 500px width and 450px height.
// -------------------------------------------------------
//         setLayout(new GridLayout(7, 2, 10, 10));
//   -> Configures a 7-row by 2-column grid layout with 10px horizontal and vertical gaps.
// -------------------------------------------------------
//         JLabel heading = new JLabel("COLLEGE UTILITY APPLICATION");
//   -> Creates heading label at top of the form.
// -------------------------------------------------------
//         heading.setHorizontalAlignment(JLabel.CENTER);
//   -> Centers heading text horizontally inside its grid cell.
// -------------------------------------------------------
//         l1 = new JLabel("Enter First Value:");
//   -> Initializes first input label.
// -------------------------------------------------------
//         l2 = new JLabel("Enter Second Value:");
//   -> Initializes second input label.
// -------------------------------------------------------
//         l3 = new JLabel("Enter Third Value:");
//   -> Initializes third input label.
// -------------------------------------------------------
//         t1 = new JTextField();
//   -> Creates first text field t1.
// -------------------------------------------------------
//         t2 = new JTextField();
//   -> Creates second text field t2.
// -------------------------------------------------------
//         t3 = new JTextField();
//   -> Creates third text field t3.
// -------------------------------------------------------
//         grade = new JButton("Grade Calculation");
//   -> Creates button for grade calculation.
// -------------------------------------------------------
//         attendance = new JButton("Attendance Calculation");
//   -> Creates button for attendance percentage calculation.
// -------------------------------------------------------
//         fee = new JButton("Fee Calculation");
//   -> Creates button for remaining fee calculation.
// -------------------------------------------------------
//         convert = new JButton("Unit Conversion");
//   -> Creates button for Celsius-to-Fahrenheit unit conversion.
// -------------------------------------------------------
//         clear = new JButton("Clear");
//   -> Creates button to clear text fields and reset result label.
// -------------------------------------------------------
//         result = new JLabel("Result will be displayed here");
//   -> Initializes result label with placeholder message.
// -------------------------------------------------------
//         grade.addActionListener(this);
//   -> Registers this class as ActionListener for grade button.
// -------------------------------------------------------
//         attendance.addActionListener(this);
//   -> Registers this class as ActionListener for attendance button.
// -------------------------------------------------------
//         fee.addActionListener(this);
//   -> Registers this class as ActionListener for fee button.
// -------------------------------------------------------
//         convert.addActionListener(this);
//   -> Registers this class as ActionListener for convert button.
// -------------------------------------------------------
//         clear.addActionListener(this);
//   -> Registers this class as ActionListener for clear button.
// -------------------------------------------------------
//         add(heading);
//   -> Adds heading label to row 1, col 1.
// -------------------------------------------------------
//         add(new JLabel(""));
//   -> Adds an empty spacer label to row 1, col 2.
// -------------------------------------------------------
//         add(l1);
//   -> Adds first value label to row 2, col 1.
// -------------------------------------------------------
//         add(t1);
//   -> Adds first text field to row 2, col 2.
// -------------------------------------------------------
//         add(l2);
//   -> Adds second value label to row 3, col 1.
// -------------------------------------------------------
//         add(t2);
//   -> Adds second text field to row 3, col 2.
// -------------------------------------------------------
//         add(l3);
//   -> Adds third value label to row 4, col 1.
// -------------------------------------------------------
//         add(t3);
//   -> Adds third text field to row 4, col 2.
// -------------------------------------------------------
//         add(grade);
//   -> Adds Grade Calculation button to row 5, col 1.
// -------------------------------------------------------
//         add(attendance);
//   -> Adds Attendance Calculation button to row 5, col 2.
// -------------------------------------------------------
//         add(fee);
//   -> Adds Fee Calculation button to row 6, col 1.
// -------------------------------------------------------
//         add(convert);
//   -> Adds Unit Conversion button to row 6, col 2.
// -------------------------------------------------------
//         add(clear);
//   -> Adds Clear button to row 7, col 1.
// -------------------------------------------------------
//         add(result);
//   -> Adds result label to row 7, col 2.
// -------------------------------------------------------
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//   -> Terminates application when window is closed.
// -------------------------------------------------------
//         setVisible(true);
//   -> Makes JFrame window visible on screen.
// -------------------------------------------------------
//     }
//   -> Closes CollegeUtility constructor.
// -------------------------------------------------------
//     public void actionPerformed(ActionEvent e) {
//   -> Handles button click events across all registered buttons.
// -------------------------------------------------------
//         try {
//   -> Starts try block to catch invalid numeric parsing (NumberFormatException).
// -------------------------------------------------------
//             if (e.getSource() == grade) {
//   -> Checks if Grade Calculation button was clicked.
// -------------------------------------------------------
//                 double marks = Double.parseDouble(t1.getText());
//   -> Parses marks from t1 as double.
// -------------------------------------------------------
//                 if (marks >= 90)
//   -> Checks if marks >= 90.
// -------------------------------------------------------
//                     result.setText("Grade: A+");
//   -> Sets grade A+ in result label.
// -------------------------------------------------------
//                 else if (marks >= 80)
//   -> Checks if marks >= 80.
// -------------------------------------------------------
//                     result.setText("Grade: A");
//   -> Sets grade A in result label.
// -------------------------------------------------------
//                 else if (marks >= 70)
//   -> Checks if marks >= 70.
// -------------------------------------------------------
//                     result.setText("Grade: B");
//   -> Sets grade B in result label.
// -------------------------------------------------------
//                 else if (marks >= 60)
//   -> Checks if marks >= 60.
// -------------------------------------------------------
//                     result.setText("Grade: C");
//   -> Sets grade C in result label.
// -------------------------------------------------------
//                 else if (marks >= 50)
//   -> Checks if marks >= 50.
// -------------------------------------------------------
//                     result.setText("Grade: D");
//   -> Sets grade D in result label.
// -------------------------------------------------------
//                 else
//   -> Executes for marks < 50.
// -------------------------------------------------------
//                     result.setText("Grade: F");
//   -> Sets grade F in result label.
// -------------------------------------------------------
//                 if (marks < 0 || marks > 100)
//   -> Checks if marks fall outside valid 0..100 range.
// -------------------------------------------------------
//                     result.setText("Invalid Marks!");
//   -> Overrides result text with "Invalid Marks!" when out of range.
// -------------------------------------------------------
//             }
//   -> Closes grade calculation branch.
// -------------------------------------------------------
//             else if (e.getSource() == attendance) {
//   -> Checks if Attendance Calculation button was clicked.
// -------------------------------------------------------
//                 double attended = Double.parseDouble(t1.getText());
//   -> Parses attended classes from t1 as double.
// -------------------------------------------------------
//                 double total = Double.parseDouble(t2.getText());
//   -> Parses total classes from t2 as double.
// -------------------------------------------------------
//                 if (total <= 0 || attended < 0 || attended > total) {
//   -> Validates that total > 0 and 0 <= attended <= total.
// -------------------------------------------------------
//                     result.setText("Invalid Attendance Details!");
//   -> Displays validation error in result label if invalid.
// -------------------------------------------------------
//                 } else {
//   -> Computes percentage for valid attendance inputs.
// -------------------------------------------------------
//                     double percentage = (attended / total) * 100;
//   -> Calculates attendance percentage.
// -------------------------------------------------------
//                     result.setText(String.format(
//   -> Formats attendance percentage string to 2 decimal places.
// -------------------------------------------------------
//                         "Attendance: %.2f%%", percentage));
//   -> Updates result label with formatted percentage.
// -------------------------------------------------------
//                 }
//   -> Closes attendance if-else block.
// -------------------------------------------------------
//             }
//   -> Closes attendance calculation branch.
// -------------------------------------------------------
//             else if (e.getSource() == fee) {
//   -> Checks if Fee Calculation button was clicked.
// -------------------------------------------------------
//                 double totalFee = Double.parseDouble(t1.getText());
//   -> Parses total fee from t1 as double.
// -------------------------------------------------------
//                 double paid = Double.parseDouble(t2.getText());
//   -> Parses paid amount from t2 as double.
// -------------------------------------------------------
//                 if (totalFee < 0 || paid < 0 || paid > totalFee) {
//   -> Validates non-negative amounts and paid <= totalFee.
// -------------------------------------------------------
//                     result.setText("Invalid Fee Details!");
//   -> Displays validation error in result label if invalid.
// -------------------------------------------------------
//                 } else {
//   -> Calculates remaining balance for valid inputs.
// -------------------------------------------------------
//                     double balance = totalFee - paid;
//   -> Computes unpaid balance totalFee - paid.
// -------------------------------------------------------
//                     result.setText("Remaining Fee: Rs. " + balance);
//   -> Updates result label with remaining fee amount.
// -------------------------------------------------------
//                 }
//   -> Closes fee if-else block.
// -------------------------------------------------------
//             }
//   -> Closes fee calculation branch.
// -------------------------------------------------------
//             else if (e.getSource() == convert) {
//   -> Checks if Unit Conversion button was clicked.
// -------------------------------------------------------
//                 double celsius = Double.parseDouble(t1.getText());
//   -> Parses temperature in Celsius from t1 as double.
// -------------------------------------------------------
//                 double fahrenheit = (celsius * 9 / 5) + 32;
//   -> Converts Celsius to Fahrenheit using (C * 9/5) + 32.
// -------------------------------------------------------
//                 result.setText(String.format(
//   -> Formats converted Fahrenheit value to 2 decimal places.
// -------------------------------------------------------
//                     "Temperature: %.2f Fahrenheit", fahrenheit));
//   -> Updates result label with converted temperature.
// -------------------------------------------------------
//             }
//   -> Closes unit conversion branch.
// -------------------------------------------------------
//             else if (e.getSource() == clear) {
//   -> Checks if Clear button was clicked.
// -------------------------------------------------------
//                 t1.setText("");
//   -> Clears text field t1.
// -------------------------------------------------------
//                 t2.setText("");
//   -> Clears text field t2.
// -------------------------------------------------------
//                 t3.setText("");
//   -> Clears text field t3.
// -------------------------------------------------------
//                 result.setText("Result will be displayed here");
//   -> Resets result label to initial placeholder text.
// -------------------------------------------------------
//             }
//   -> Closes clear branch.
// -------------------------------------------------------
//         } catch (NumberFormatException ex) {
//   -> Catches non-numeric or empty input when Double.parseDouble runs.
// -------------------------------------------------------
//             JOptionPane.showMessageDialog(
//   -> Shows popup alert dialog informing user to enter valid numbers.
// -------------------------------------------------------
//                 this, "Please enter valid numeric values!");
//   -> Parent frame and error message for popup dialog.
// -------------------------------------------------------
//         }
//   -> Closes catch block.
// -------------------------------------------------------
//     }
//   -> Closes actionPerformed method.
// -------------------------------------------------------
//     public static void main(String[] args) {
//   -> Entry point of Java program.
// -------------------------------------------------------
//         new CollegeUtility();
//   -> Instantiates CollegeUtility and launches the GUI.
// -------------------------------------------------------
//     }
//   -> Closes main method.
// -------------------------------------------------------
// }
//   -> Closes CollegeUtility class.
// -------------------------------------------------------

// ================================================================================
// 2. SUMMARY
// ================================================================================
//
// This Java Swing desktop application (`CollegeUtility`) extends `JFrame` and
// implements `ActionListener` to provide four daily college utilities plus a
// form reset button inside a 7x2 `GridLayout` window:
//
// - UI & Event Setup (Constructor): Creates labels `l1, l2, l3`, text fields
//   `t1, t2, t3`, buttons `grade, attendance, fee, convert, clear`, and label
//   `result`, registering `this` as `ActionListener` on all five buttons.
// - Grade Calculation (`grade`): Reads `marks` from `t1`, assigns A+ (>=90),
//   A (>=80), B (>=70), C (>=60), D (>=50), or F (<50), and flags `"Invalid Marks!"`
//   if `< 0` or `> 100`.
// - Attendance Calculation (`attendance`): Reads `attended` (`t1`) and `total`
//   (`t2`), validates `total > 0` and `0 <= attended <= total`, and displays
//   `(attended / total) * 100` formatted to 2 decimal places.
// - Fee Calculation (`fee`): Reads `totalFee` (`t1`) and `paid` (`t2`), validates
//   non-negative values with `paid <= totalFee`, and displays `totalFee - paid`.
// - Unit Conversion (`convert`): Reads `celsius` (`t1`), converts via
//   `(celsius * 9 / 5) + 32`, and displays Fahrenheit formatted to 2 decimals.
// - Clear (`clear`): Empties `t1`, `t2`, `t3` and resets `result` label.
// - Error Handling (`catch NumberFormatException`): Displays a warning popup
//   when inputs cannot be parsed as `double`.

// ================================================================================
// 3. STEP-BY-STEP ITERATION WITH VISUAL BOXES
// ================================================================================
//
// Sample User Flow:
//   Step 1: Launch app -> main() instantiates CollegeUtility
//   Step 2: Enter t1="85", click Grade Calculation -> Grade: A
//   Step 3: Enter t1="42", t2="50", click Attendance Calculation -> Attendance: 84.00%
//   Step 4: Enter t1="50000", t2="32000", click Fee Calculation -> Remaining Fee: Rs. 18000.0
//   Step 5: Enter t1="25", click Unit Conversion -> Temperature: 77.00 Fahrenheit
//   Step 6: Click Clear -> t1="", t2="", t3="", result="Result will be displayed here"
//
// --------------------------------------------------------------------------------
// STEP 1: Initial GUI State (After Constructor)
// --------------------------------------------------------------------------------
// State: t1="" | t2="" | t3="" | result="Result will be displayed here"
//
// +------------------------------------------------------------------------+
// | COLLEGE UTILITY APPLICATION                                            |
// +------------------------------------------------------------------------+
// | Enter First Value:  [        ]   Enter Second Value: [        ]        |
// | Enter Third Value:  [        ]                                         |
// | [ Grade Calculation ]            [ Attendance Calculation ]            |
// | [ Fee Calculation ]              [ Unit Conversion ]                   |
// | [ Clear ]                        Result: Result will be displayed here |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 2: Grade Calculation (t1 = "85" -> marks = 85.0)
// --------------------------------------------------------------------------------
// - Double.parseDouble("85") -> 85.0; 85.0 >= 80 -> result = "Grade: A".
// State: t1="85" | marks=85.0 | result="Grade: A"
//
// +------------------------------------------------------------------------+
// | Input t1: [ 85 ]   ->   Result: Grade: A                               |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 3: Attendance Calculation (t1 = "42", t2 = "50")
// --------------------------------------------------------------------------------
// - attended = 42.0, total = 50.0 (valid: 50 > 0, 0 <= 42 <= 50).
// - percentage = (42.0 / 50.0) * 100 = 84.0 -> result = "Attendance: 84.00%".
// State: t1="42" | t2="50" | percentage=84.0 | result="Attendance: 84.00%"
//
// +------------------------------------------------------------------------+
// | Input t1: [ 42 ], t2: [ 50 ]   ->   Result: Attendance: 84.00%         |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 4: Fee Calculation (t1 = "50000", t2 = "32000")
// --------------------------------------------------------------------------------
// - totalFee = 50000.0, paid = 32000.0 (valid).
// - balance = 50000.0 - 32000.0 = 18000.0 -> result = "Remaining Fee: Rs. 18000.0".
// State: t1="50000" | t2="32000" | balance=18000.0 | result="Remaining Fee: Rs. 18000.0"
//
// +------------------------------------------------------------------------+
// | Input t1: [ 50000 ], t2: [ 32000 ] -> Result: Remaining Fee: Rs. 18000.0|
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 5: Unit Conversion (t1 = "25" -> celsius = 25.0)
// --------------------------------------------------------------------------------
// - fahrenheit = (25.0 * 9 / 5) + 32 = 45.0 + 32 = 77.0.
// - result updates to "Temperature: 77.00 Fahrenheit".
// State: t1="25" | celsius=25.0 | fahrenheit=77.0 | result="Temperature: 77.00 Fahrenheit"
//
// +------------------------------------------------------------------------+
// | Input t1: [ 25 ]   ->   Result: Temperature: 77.00 Fahrenheit          |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 6: Clear Action
// --------------------------------------------------------------------------------
// - t1, t2, t3 set to ""; result reset to "Result will be displayed here".
// State: t1="" | t2="" | t3="" | result="Result will be displayed here"
//
// +------------------------------------------------------------------------+
// | Inputs: [ ], [ ], [ ]   ->   Result: Result will be displayed here     |
// +------------------------------------------------------------------------+
