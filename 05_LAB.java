import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RailwayReservation extends JFrame
        implements ActionListener, MouseListener {

    JTextField nameField;
    JComboBox<String> trainBox;
    JComboBox<String> classBox;
    JCheckBox mealBox;
    JButton bookButton, clearButton;
    JLabel statusLabel;

    RailwayReservation() {

        setTitle("Railway Reservation System");
        setSize(500, 400);
        setLayout(new GridLayout(7, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Passenger Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Select Train:"));
        String trains[] = {
            "Mangalore Express",
            "Kerala Express",
            "Rajdhani Express"
        };
        trainBox = new JComboBox<>(trains);
        add(trainBox);

        add(new JLabel("Select Class:"));
        String classes[] = {
            "Sleeper",
            "AC 3 Tier",
            "AC 2 Tier",
            "AC First Class"
        };
        classBox = new JComboBox<>(classes);
        add(classBox);

        add(new JLabel("Meal Required:"));
        mealBox = new JCheckBox("Yes");
        add(mealBox);

        bookButton = new JButton("Book Ticket");
        clearButton = new JButton("Clear");

        add(bookButton);
        add(clearButton);

        statusLabel = new JLabel("Select options and book your ticket.");
        add(statusLabel);

        bookButton.addActionListener(this);
        clearButton.addActionListener(this);

        nameField.addMouseListener(this);
        bookButton.addMouseListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == bookButton) {

            String name = nameField.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter passenger name."
                );
                return;
            }

            String train = (String) trainBox.getSelectedItem();
            String travelClass = (String) classBox.getSelectedItem();

            String meal = mealBox.isSelected()
                    ? "Required"
                    : "Not Required";

            JOptionPane.showMessageDialog(
                this,
                "Ticket Booked Successfully!\n\n" +
                "Passenger: " + name + "\n" +
                "Train: " + train + "\n" +
                "Class: " + travelClass + "\n" +
                "Meal: " + meal
            );

            statusLabel.setText("Ticket booked successfully.");
        }

        else if (e.getSource() == clearButton) {

            nameField.setText("");
            trainBox.setSelectedIndex(0);
            classBox.setSelectedIndex(0);
            mealBox.setSelected(false);

            statusLabel.setText("Form cleared.");
        }
    }

    public void mouseEntered(MouseEvent e) {
        statusLabel.setText("Mouse entered the component.");
    }

    public void mouseExited(MouseEvent e) {
        statusLabel.setText("Mouse exited the component.");
    }

    public void mouseClicked(MouseEvent e) {
        statusLabel.setText("Mouse clicked.");
    }

    public void mousePressed(MouseEvent e) {
        statusLabel.setText("Mouse pressed.");
    }

    public void mouseReleased(MouseEvent e) {
        statusLabel.setText("Mouse released.");
    }

    public static void main(String[] args) {
        new RailwayReservation();
    }
}

// ================================================================================
// 1. LINE-BY-LINE EXPLANATION
// ================================================================================

// import javax.swing.*;
//   -> Imports Swing GUI components (JFrame, JTextField, JComboBox, JCheckBox, JButton, JLabel, JOptionPane).
// -------------------------------------------------------
// import java.awt.*;
//   -> Imports AWT layout and GUI support classes such as GridLayout.
// -------------------------------------------------------
// import java.awt.event.*;
//   -> Imports AWT event classes and listener interfaces (ActionListener, ActionEvent, MouseListener, MouseEvent).
// -------------------------------------------------------
// public class RailwayReservation extends JFrame
//   -> Declares public class RailwayReservation inheriting from JFrame to act as the main application window.
// -------------------------------------------------------
//         implements ActionListener, MouseListener {
//   -> Implements ActionListener (for button clicks) and MouseListener (for mouse hover/press/release/click events).
// -------------------------------------------------------
//     JTextField nameField;
//   -> Declares text input field for entering passenger name.
// -------------------------------------------------------
//     JComboBox<String> trainBox;
//   -> Declares dropdown combo box for selecting a train.
// -------------------------------------------------------
//     JComboBox<String> classBox;
//   -> Declares dropdown combo box for selecting travel class.
// -------------------------------------------------------
//     JCheckBox mealBox;
//   -> Declares checkbox indicating whether a meal is required.
// -------------------------------------------------------
//     JButton bookButton, clearButton;
//   -> Declares action buttons for booking a ticket and clearing form inputs.
// -------------------------------------------------------
//     JLabel statusLabel;
//   -> Declares status label at bottom to display feedback messages.
// -------------------------------------------------------
//     RailwayReservation() {
//   -> Constructor that builds and initializes the GUI components and event listeners.
// -------------------------------------------------------
//         setTitle("Railway Reservation System");
//   -> Sets window title bar text.
// -------------------------------------------------------
//         setSize(500, 400);
//   -> Sets window width to 500 pixels and height to 400 pixels.
// -------------------------------------------------------
//         setLayout(new GridLayout(7, 2, 10, 10));
//   -> Sets a 7-row by 2-column grid layout with 10px horizontal and vertical gaps.
// -------------------------------------------------------
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//   -> Configures application to exit when the window close button is clicked.
// -------------------------------------------------------
//         add(new JLabel("Passenger Name:"));
//   -> Adds a text label prompting for passenger name to the frame.
// -------------------------------------------------------
//         nameField = new JTextField();
//   -> Instantiates JTextField for passenger name input.
// -------------------------------------------------------
//         add(nameField);
//   -> Adds nameField to the frame grid.
// -------------------------------------------------------
//         add(new JLabel("Select Train:"));
//   -> Adds a label prompting for train selection.
// -------------------------------------------------------
//         String trains[] = {
//   -> Starts array initialization of available train names.
// -------------------------------------------------------
//             "Mangalore Express",
//   -> First train option.
// -------------------------------------------------------
//             "Kerala Express",
//   -> Second train option.
// -------------------------------------------------------
//             "Rajdhani Express"
//   -> Third train option.
// -------------------------------------------------------
//         };
//   -> Ends trains array initialization.
// -------------------------------------------------------
//         trainBox = new JComboBox<>(trains);
//   -> Creates dropdown JComboBox populated with train options.
// -------------------------------------------------------
//         add(trainBox);
//   -> Adds trainBox to the frame grid.
// -------------------------------------------------------
//         add(new JLabel("Select Class:"));
//   -> Adds a label prompting for travel class selection.
// -------------------------------------------------------
//         String classes[] = {
//   -> Starts array initialization of available travel classes.
// -------------------------------------------------------
//             "Sleeper",
//   -> First class option.
// -------------------------------------------------------
//             "AC 3 Tier",
//   -> Second class option.
// -------------------------------------------------------
//             "AC 2 Tier",
//   -> Third class option.
// -------------------------------------------------------
//             "AC First Class"
//   -> Fourth class option.
// -------------------------------------------------------
//         };
//   -> Ends classes array initialization.
// -------------------------------------------------------
//         classBox = new JComboBox<>(classes);
//   -> Creates dropdown JComboBox populated with travel classes.
// -------------------------------------------------------
//         add(classBox);
//   -> Adds classBox to the frame grid.
// -------------------------------------------------------
//         add(new JLabel("Meal Required:"));
//   -> Adds a label for meal selection.
// -------------------------------------------------------
//         mealBox = new JCheckBox("Yes");
//   -> Creates checkbox labeled "Yes" for meal preference.
// -------------------------------------------------------
//         add(mealBox);
//   -> Adds mealBox to the frame grid.
// -------------------------------------------------------
//         bookButton = new JButton("Book Ticket");
//   -> Creates button labeled "Book Ticket".
// -------------------------------------------------------
//         clearButton = new JButton("Clear");
//   -> Creates button labeled "Clear".
// -------------------------------------------------------
//         add(bookButton);
//   -> Adds bookButton to the frame grid.
// -------------------------------------------------------
//         add(clearButton);
//   -> Adds clearButton to the frame grid.
// -------------------------------------------------------
//         statusLabel = new JLabel("Select options and book your ticket.");
//   -> Initializes statusLabel with initial prompt message.
// -------------------------------------------------------
//         add(statusLabel);
//   -> Adds statusLabel to the frame grid.
// -------------------------------------------------------
//         bookButton.addActionListener(this);
//   -> Registers this RailwayReservation instance to listen for action events on bookButton.
// -------------------------------------------------------
//         clearButton.addActionListener(this);
//   -> Registers this RailwayReservation instance to listen for action events on clearButton.
// -------------------------------------------------------
//         nameField.addMouseListener(this);
//   -> Registers mouse listener on nameField to detect mouse interactions over the text field.
// -------------------------------------------------------
//         bookButton.addMouseListener(this);
//   -> Registers mouse listener on bookButton to detect mouse interactions over the button.
// -------------------------------------------------------
//         setVisible(true);
//   -> Makes the JFrame window visible on screen.
// -------------------------------------------------------
//     }
//   -> Closes RailwayReservation constructor.
// -------------------------------------------------------
//     public void actionPerformed(ActionEvent e) {
//   -> Callback method invoked whenever an ActionEvent (such as button click) occurs.
// -------------------------------------------------------
//         if (e.getSource() == bookButton) {
//   -> Checks whether the event originated from bookButton.
// -------------------------------------------------------
//             String name = nameField.getText();
//   -> Retrieves current text entered in nameField.
// -------------------------------------------------------
//             if (name.isEmpty()) {
//   -> Checks if passenger name is blank/empty.
// -------------------------------------------------------
//                 JOptionPane.showMessageDialog(
//   -> Displays a modal popup warning dialog when name is empty.
// -------------------------------------------------------
//                     this,
//   -> Sets parent component of the dialog to this JFrame.
// -------------------------------------------------------
//                     "Please enter passenger name."
//   -> Message text shown in validation dialog.
// -------------------------------------------------------
//                 );
//   -> Ends JOptionPane.showMessageDialog call.
// -------------------------------------------------------
//                 return;
//   -> Exits actionPerformed early without booking ticket.
// -------------------------------------------------------
//             }
//   -> Closes empty-name validation block.
// -------------------------------------------------------
//             String train = (String) trainBox.getSelectedItem();
//   -> Retrieves selected train string from trainBox.
// -------------------------------------------------------
//             String travelClass = (String) classBox.getSelectedItem();
//   -> Retrieves selected travel class string from classBox.
// -------------------------------------------------------
//             String meal = mealBox.isSelected()
//   -> Evaluates whether mealBox checkbox is checked.
// -------------------------------------------------------
//                     ? "Required"
//   -> Value assigned to meal if checked.
// -------------------------------------------------------
//                     : "Not Required";
//   -> Value assigned to meal if unchecked.
// -------------------------------------------------------
//             JOptionPane.showMessageDialog(
//   -> Displays confirmation popup dialog with booking summary details.
// -------------------------------------------------------
//                 this,
//   -> Parent frame for confirmation dialog.
// -------------------------------------------------------
//                 "Ticket Booked Successfully!\n\n" +
//   -> Header line of confirmation message.
// -------------------------------------------------------
//                 "Passenger: " + name + "\n" +
//   -> Appends passenger name to confirmation message.
// -------------------------------------------------------
//                 "Train: " + train + "\n" +
//   -> Appends selected train to confirmation message.
// -------------------------------------------------------
//                 "Class: " + travelClass + "\n" +
//   -> Appends selected class to confirmation message.
// -------------------------------------------------------
//                 "Meal: " + meal
//   -> Appends meal requirement status to confirmation message.
// -------------------------------------------------------
//             );
//   -> Ends confirmation JOptionPane.showMessageDialog call.
// -------------------------------------------------------
//             statusLabel.setText("Ticket booked successfully.");
//   -> Updates statusLabel text to reflect completed booking.
// -------------------------------------------------------
//         }
//   -> Closes bookButton handling branch.
// -------------------------------------------------------
//         else if (e.getSource() == clearButton) {
//   -> Checks whether the event originated from clearButton.
// -------------------------------------------------------
//             nameField.setText("");
//   -> Clears passenger name text field to empty string.
// -------------------------------------------------------
//             trainBox.setSelectedIndex(0);
//   -> Resets train dropdown selection to first item (index 0).
// -------------------------------------------------------
//             classBox.setSelectedIndex(0);
//   -> Resets class dropdown selection to first item (index 0).
// -------------------------------------------------------
//             mealBox.setSelected(false);
//   -> Unchecks mealBox checkbox.
// -------------------------------------------------------
//             statusLabel.setText("Form cleared.");
//   -> Updates statusLabel text to indicate form reset.
// -------------------------------------------------------
//         }
//   -> Closes clearButton handling branch.
// -------------------------------------------------------
//     }
//   -> Closes actionPerformed method.
// -------------------------------------------------------
//     public void mouseEntered(MouseEvent e) {
//   -> Triggered when mouse cursor enters a registered component (nameField or bookButton).
// -------------------------------------------------------
//         statusLabel.setText("Mouse entered the component.");
//   -> Updates statusLabel with mouse-enter feedback.
// -------------------------------------------------------
//     }
//   -> Closes mouseEntered method.
// -------------------------------------------------------
//     public void mouseExited(MouseEvent e) {
//   -> Triggered when mouse cursor leaves a registered component.
// -------------------------------------------------------
//         statusLabel.setText("Mouse exited the component.");
//   -> Updates statusLabel with mouse-exit feedback.
// -------------------------------------------------------
//     }
//   -> Closes mouseExited method.
// -------------------------------------------------------
//     public void mouseClicked(MouseEvent e) {
//   -> Triggered when mouse button is pressed and released on a registered component.
// -------------------------------------------------------
//         statusLabel.setText("Mouse clicked.");
//   -> Updates statusLabel with mouse-click feedback.
// -------------------------------------------------------
//     }
//   -> Closes mouseClicked method.
// -------------------------------------------------------
//     public void mousePressed(MouseEvent e) {
//   -> Triggered when mouse button is pressed down on a registered component.
// -------------------------------------------------------
//         statusLabel.setText("Mouse pressed.");
//   -> Updates statusLabel with mouse-press feedback.
// -------------------------------------------------------
//     }
//   -> Closes mousePressed method.
// -------------------------------------------------------
//     public void mouseReleased(MouseEvent e) {
//   -> Triggered when mouse button is released on a registered component.
// -------------------------------------------------------
//         statusLabel.setText("Mouse released.");
//   -> Updates statusLabel with mouse-release feedback.
// -------------------------------------------------------
//     }
//   -> Closes mouseReleased method.
// -------------------------------------------------------
//     public static void main(String[] args) {
//   -> Main entry point of the Java application.
// -------------------------------------------------------
//         new RailwayReservation();
//   -> Creates an instance of RailwayReservation, launching the Swing GUI window.
// -------------------------------------------------------
//     }
//   -> Closes main method.
// -------------------------------------------------------
// }
//   -> Closes RailwayReservation class.
// -------------------------------------------------------

// ================================================================================
// 2. SUMMARY
// ================================================================================
//
// This Java Swing application (`RailwayReservation`) extends `JFrame` and
// implements `ActionListener` and `MouseListener` to provide an interactive
// GUI for booking railway tickets:
//
// - UI Setup (Constructor): Builds a 7x2 `GridLayout` window (500x400) with
//   `nameField` (`JTextField`), `trainBox` (`JComboBox`), `classBox` (`JComboBox`),
//   `mealBox` (`JCheckBox`), `bookButton` and `clearButton` (`JButton`), and
//   `statusLabel` (`JLabel`). Registers `ActionListener` on both buttons and
//   `MouseListener` on `nameField` and `bookButton`.
// - `actionPerformed(ActionEvent e)`:
//   * `bookButton`: Validates `nameField` is non-empty (shows warning dialog if
//     empty), reads selected train, class, and meal option, shows a booking
//     confirmation dialog, and updates `statusLabel`.
//   * `clearButton`: Resets `nameField` to `""`, resets `trainBox` and `classBox`
//     to index `0`, unchecks `mealBox`, and updates `statusLabel`.
// - `MouseListener` callbacks (`mouseEntered`, `mouseExited`, `mouseClicked`,
//   `mousePressed`, `mouseReleased`): Update `statusLabel` whenever mouse
//   interactions occur on `nameField` or `bookButton`.
// - `main()`: Instantiates `RailwayReservation()` to display the GUI.

// ================================================================================
// 3. STEP-BY-STEP ITERATION WITH VISUAL BOXES
// ================================================================================
//
// Sample User Flow:
//   Step 1: Launch app -> main() creates RailwayReservation JFrame
//   Step 2: Move mouse over nameField -> mouseEntered fires
//   Step 3: Fill name="Aarav", train="Kerala Express", class="AC 2 Tier", meal=checked
//   Step 4: Click bookButton -> mousePressed, mouseReleased, mouseClicked, actionPerformed
//   Step 5: Click clearButton -> actionPerformed resets all inputs
//
// --------------------------------------------------------------------------------
// STEP 1: Initial GUI State (After Constructor Finishes)
// --------------------------------------------------------------------------------
// State: nameField="" | trainBox[0]="Mangalore Express" | classBox[0]="Sleeper"
//        mealBox=false | statusLabel="Select options and book your ticket."
//
// +------------------------------------------------------------------------+
// | Railway Reservation System                                             |
// +------------------------------------------------------------------------+
// | Passenger Name: [                  ]                                   |
// | Select Train:   [ Mangalore Express v ]                                |
// | Select Class:   [ Sleeper v           ]                                |
// | Meal Required:  [ ] Yes                                                |
// | [ Book Ticket ]   [ Clear ]                                            |
// | Status: Select options and book your ticket.                           |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 2: Mouse Enters nameField -> mouseEntered(MouseEvent e)
// --------------------------------------------------------------------------------
// Event: MouseEvent on nameField -> mouseEntered() runs.
// State: statusLabel="Mouse entered the component." (form inputs unchanged)
//
// +------------------------------------------------------------------------+
// | Status: Mouse entered the component.                                   |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 3: User Enters Form Selections
// --------------------------------------------------------------------------------
// State: nameField="Aarav" | trainBox="Kerala Express" | classBox="AC 2 Tier"
//        mealBox=true ("Required")
//
// +------------------------------------------------------------------------+
// | Passenger Name: [ Aarav            ]                                   |
// | Select Train:   [ Kerala Express v    ]                                |
// | Select Class:   [ AC 2 Tier v         ]                                |
// | Meal Required:  [x] Yes                                                |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 4: User Clicks bookButton -> actionPerformed(ActionEvent e)
// --------------------------------------------------------------------------------
// - e.getSource() == bookButton -> true.
// - name = "Aarav" (not empty).
// - train = "Kerala Express", travelClass = "AC 2 Tier", meal = "Required".
// - Opens JOptionPane confirmation dialog with booking details.
// - statusLabel updates to "Ticket booked successfully.".
// State: name="Aarav" | train="Kerala Express" | class="AC 2 Tier" | meal="Required"
//        statusLabel="Ticket booked successfully."
//
// +------------------------------------------------------------------------+
// | Dialog: Ticket Booked Successfully!                                    |
// | Passenger: Aarav | Train: Kerala Express | Class: AC 2 Tier | Meal: Required|
// | Status: Ticket booked successfully.                                    |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 5: User Clicks clearButton -> actionPerformed(ActionEvent e)
// --------------------------------------------------------------------------------
// - e.getSource() == clearButton -> true.
// - nameField.setText("") -> ""
// - trainBox.setSelectedIndex(0) -> "Mangalore Express"
// - classBox.setSelectedIndex(0) -> "Sleeper"
// - mealBox.setSelected(false) -> false
// - statusLabel.setText("Form cleared.")
// State: nameField="" | trainBox="Mangalore Express" | classBox="Sleeper"
//        mealBox=false | statusLabel="Form cleared."
//
// +------------------------------------------------------------------------+
// | Passenger Name: [                  ]                                   |
// | Select Train:   [ Mangalore Express v ]                                |
// | Select Class:   [ Sleeper v           ]                                |
// | Meal Required:  [ ] Yes                                                |
// | Status: Form cleared.                                                  |
// +------------------------------------------------------------------------+
