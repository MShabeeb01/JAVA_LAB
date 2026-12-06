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
// 1. BLOCKWISE EXPLANATION
// ================================================================================
//
// 1. IMPORTS & CLASS DECLARATION
//    - javax.swing.*    : GUI widgets (JFrame, JLabel, JTextField, JButton, JOptionPane).
//    - java.awt.*       : Layout managers and UI classes (GridLayout).
//    - java.awt.event.* : Event handling (ActionEvent, ActionListener).
//    - CollegeUtility extends JFrame implements ActionListener: Acts as both the
//      application window and the central event handler for button clicks.
//
// 2. FIELDS & CONSTRUCTOR (CollegeUtility())
//    - Declares input labels (l1, l2), text fields (t1, t2), 5 buttons (grade,
//      attendance, fee, convert, clear), and output label (result).
//    - Sets window title ("College Utility Application"), size (680x420), and a
//      6x2 GridLayout with 10px gaps.
//    - Registers `this` as ActionListener on all 5 buttons.
//    - Adds components in row-major order (using an empty JLabel("") to pad the
//      first row's second cell), sets EXIT_ON_CLOSE, and calls setVisible(true).
//
// 3. ACTION DISPATCHER & ERROR HANDLING (actionPerformed + try/catch)
//    - Runs whenever any registered button is clicked.
//    - Wraps parsing in `try` and catches `NumberFormatException` to show a
//      popup dialog ("Please enter valid numeric values!") on blank or non-numeric
//      input.
//
// 4. CALCULATION & CONTROL BRANCHES
//    - grade      : Parses marks from t1; flags out-of-range (< 0 or > 100);
//                   assigns A+ (>= 90), A (>= 80), B (>= 70), C (>= 60),
//                   D (>= 50), or F (< 50) formatted to 2 decimals.
//    - attendance : Parses attended (t1) and total (t2); checks total > 0 and
//                   0 <= attended <= total; computes (attended / total) * 100
//                   formatted to 2 decimals.
//    - fee        : Parses totalFee (t1) and paid (t2); checks non-negative values
//                   with paid <= totalFee; displays remaining balance (totalFee - paid).
//    - convert    : Parses Celsius from t1; computes (celsius * 9 / 5) + 32;
//                   displays Fahrenheit formatted to 2 decimals.
//    - clear      : Resets t1 and t2 to "" and restores default result text.
//                   (Note: active code uses 2 fields in a 6x2 grid rather than the
//                   3 fields / 7x2 grid referenced in the trailing comments.)
//
// 5. ENTRY POINT (main)
//    - Instantiates `new CollegeUtility()` to create and show the GUI window.

// ================================================================================
// 2. SUMMARY
// ================================================================================
//
// This Java Swing desktop application (`CollegeUtility`) extends `JFrame` and
// implements `ActionListener` to provide four daily college utilities plus a
// form reset button inside a 6x2 `GridLayout` window:
//
// - UI & Event Setup (Constructor): Creates labels `l1, l2`, text fields
//   `t1, t2`, buttons `grade, attendance, fee, convert, clear`, and label
//   `result`, registering `this` as `ActionListener` on all five buttons.
// - Grade Calculation (`grade`): Reads `marks` from `t1`, assigns A+ (>=90),
//   A (>=80), B (>=70), C (>=60), D (>=50), or F (<50), and flags invalid marks
//   if `< 0` or `> 100`.
// - Attendance Calculation (`attendance`): Reads `attended` (`t1`) and `total`
//   (`t2`), validates `total > 0` and `0 <= attended <= total`, and displays
//   `(attended / total) * 100` formatted to 2 decimal places.
// - Fee Calculation (`fee`): Reads `totalFee` (`t1`) and `paid` (`t2`), validates
//   non-negative values with `paid <= totalFee`, and displays `totalFee - paid`.
// - Unit Conversion (`convert`): Reads `celsius` (`t1`), converts via
//   `(celsius * 9 / 5) + 32`, and displays Fahrenheit formatted to 2 decimals.
// - Clear (`clear`): Empties `t1`, `t2` and resets `result` label.
// - Error Handling (`catch NumberFormatException`): Displays a warning popup
//   when inputs cannot be parsed as `double`.

// ================================================================================
// 3. STEP-BY-STEP ITERATION WITH VISUAL BOXES
// ================================================================================
//
// Sample User Flow:
//   Step 1: Launch app -> main() instantiates CollegeUtility
//   Step 2: Enter t1="85", click Grade Calculation -> Marks: 85.00/100 | Grade: A
//   Step 3: Enter t1="42", t2="50", click Attendance Calculation -> Attendance: 84.00%
//   Step 4: Enter t1="50000", t2="32000", click Fee Calculation -> Remaining Fee: Rs. 18000.0
//   Step 5: Enter t1="25", click Unit Conversion -> Temperature: 77.00 Fahrenheit
//   Step 6: Click Clear -> t1="", t2="", result="Result will be displayed here"
//
// --------------------------------------------------------------------------------
// STEP 1: Initial GUI State (After Constructor)
// --------------------------------------------------------------------------------
// State: t1="" | t2="" | result="Result will be displayed here"
//
// +------------------------------------------------------------------------+
// | COLLEGE UTILITY APPLICATION                                            |
// +------------------------------------------------------------------------+
// | Enter First Value (...): [        ]   Enter Second Value (...): [    ] |
// | [ Grade Calculation ]                 [ Attendance Calculation ]         |
// | [ Fee Calculation ]                   [ Unit Conversion ]                |
// | [ Clear ]                             Result: Result will be displayed here |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 2: Grade Calculation (t1 = "85" -> marks = 85.0)
// --------------------------------------------------------------------------------
// - Double.parseDouble("85") -> 85.0; 85.0 >= 80 -> result = "Marks: 85.00/100 | Grade: A".
// State: t1="85" | marks=85.0 | result="Marks: 85.00/100 | Grade: A"
//
// +------------------------------------------------------------------------+
// | Input t1: [ 85 ]   ->   Result: Marks: 85.00/100 | Grade: A            |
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
// - t1, t2 set to ""; result reset to "Result will be displayed here".
// State: t1="" | t2="" | result="Result will be displayed here"
//
// +------------------------------------------------------------------------+
// | Inputs: [ ], [ ]   ->   Result: Result will be displayed here          |
// +------------------------------------------------------------------------+
