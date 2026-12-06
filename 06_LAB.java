import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DesktopMonitor extends JFrame
        implements KeyListener, WindowListener, WindowStateListener {

    public DesktopMonitor() {
        setTitle("Desktop Event Monitor");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        addKeyListener(this);
        addWindowListener(this);
        addWindowStateListener(this);

        setFocusable(true);
        setVisible(true);

        textArea.append("Application started.\n");
        textArea.append("Press any key to monitor keyboard input.\n");
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("Key Pressed: " +
                KeyEvent.getKeyText(e.getKeyCode()));

        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.out.println("Escape pressed. Closing application.");
            dispose();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("Key Released: " +
                KeyEvent.getKeyText(e.getKeyCode()));
    }

    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println("Key Typed: " + e.getKeyChar());
    }

    @Override
    public void windowOpened(WindowEvent e) {
        System.out.println("Window opened.");
    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.out.println("Window closing.");
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Do you want to close the application?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {
        System.out.println("Window closed.");
    }

    @Override
    public void windowIconified(WindowEvent e) {
        System.out.println("Window minimized.");
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        System.out.println("Window restored.");
    }

    @Override
    public void windowActivated(WindowEvent e) {
        System.out.println("Window activated.");
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        System.out.println("Window deactivated.");
    }

    @Override
    public void windowStateChanged(WindowEvent e) {
        int state = e.getNewState();

        if ((state & JFrame.ICONIFIED) != 0) {
            System.out.println("State: Minimized");
        } else if ((e.getOldState() & JFrame.ICONIFIED) != 0) {
            System.out.println("State: Restored from minimized");
        } else {
            System.out.println("Window state changed.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DesktopMonitor());
    }
}

// ================================================================================
// 1. LINE-BY-LINE EXPLANATION
// ================================================================================

// import javax.swing.*;
//   -> Imports Swing GUI components (JFrame, JTextArea, JScrollPane, JOptionPane, SwingUtilities).
// -------------------------------------------------------
// import java.awt.*;
//   -> Imports AWT graphics and layout classes such as Font.
// -------------------------------------------------------
// import java.awt.event.*;
//   -> Imports AWT event classes and listener interfaces (KeyListener, KeyEvent, WindowListener, WindowStateListener, WindowEvent).
// -------------------------------------------------------
// public class DesktopMonitor extends JFrame
//   -> Declares public class DesktopMonitor extending JFrame to create the desktop application window.
// -------------------------------------------------------
//         implements KeyListener, WindowListener, WindowStateListener {
//   -> Implements three event listener interfaces to monitor keystrokes, window lifecycle events, and window state transitions.
// -------------------------------------------------------
//     public DesktopMonitor() {
//   -> Constructor that initializes the frame, UI text area, event listeners, and visibility.
// -------------------------------------------------------
//         setTitle("Desktop Event Monitor");
//   -> Sets the window title bar text.
// -------------------------------------------------------
//         setSize(500, 300);
//   -> Sets initial window dimensions to 500px wide by 300px tall.
// -------------------------------------------------------
//         setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
//   -> Prevents automatic window disposal on close so windowClosing() can prompt for confirmation first.
// -------------------------------------------------------
//         setLocationRelativeTo(null);
//   -> Centers the frame window on the screen.
// -------------------------------------------------------
//         JTextArea textArea = new JTextArea();
//   -> Creates a multi-line text area component for displaying startup/status messages.
// -------------------------------------------------------
//         textArea.setEditable(false);
//   -> Makes textArea read-only so users cannot directly type/edit inside it.
// -------------------------------------------------------
//         textArea.setFont(new Font("Arial", Font.PLAIN, 16));
//   -> Sets font family to Arial, plain style, and size 16 on textArea.
// -------------------------------------------------------
//         JScrollPane scrollPane = new JScrollPane(textArea);
//   -> Wraps textArea inside a scroll pane so content scrolls if it overflows.
// -------------------------------------------------------
//         add(scrollPane);
//   -> Adds scrollPane to the JFrame content pane.
// -------------------------------------------------------
//         addKeyListener(this);
//   -> Registers this DesktopMonitor instance to receive keyboard events on the frame.
// -------------------------------------------------------
//         addWindowListener(this);
//   -> Registers this DesktopMonitor instance to receive window open/close/minimize/restore/focus events.
// -------------------------------------------------------
//         addWindowStateListener(this);
//   -> Registers this DesktopMonitor instance to receive window state change events.
// -------------------------------------------------------
//         setFocusable(true);
//   -> Ensures the JFrame can receive keyboard focus for KeyListener events.
// -------------------------------------------------------
//         setVisible(true);
//   -> Displays the frame on screen, triggering initial windowOpened and windowActivated events.
// -------------------------------------------------------
//         textArea.append("Application started.\n");
//   -> Appends startup message to textArea.
// -------------------------------------------------------
//         textArea.append("Press any key to monitor keyboard input.\n");
//   -> Appends instruction message prompting user to press keys.
// -------------------------------------------------------
//     }
//   -> Closes DesktopMonitor constructor.
// -------------------------------------------------------
//     @Override
//   -> Indicates that keyPressed overrides a method from KeyListener.
// -------------------------------------------------------
//     public void keyPressed(KeyEvent e) {
//   -> Invoked when a physical key is pressed down.
// -------------------------------------------------------
//         System.out.println("Key Pressed: " +
//   -> Prints prefix label for key press event to console.
// -------------------------------------------------------
//                 KeyEvent.getKeyText(e.getKeyCode()));
//   -> Converts virtual key code (e.g., VK_A, VK_ESCAPE) into human-readable key name and prints it.
// -------------------------------------------------------
//         if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
//   -> Checks if the pressed key is the Escape key.
// -------------------------------------------------------
//             System.out.println("Escape pressed. Closing application.");
//   -> Logs Escape key exit action to console.
// -------------------------------------------------------
//             dispose();
//   -> Releases native window resources and closes the JFrame (firing windowClosed).
// -------------------------------------------------------
//         }
//   -> Closes Escape key check block.
// -------------------------------------------------------
//     }
//   -> Closes keyPressed method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that keyReleased overrides a method from KeyListener.
// -------------------------------------------------------
//     public void keyReleased(KeyEvent e) {
//   -> Invoked when a pressed key is released.
// -------------------------------------------------------
//         System.out.println("Key Released: " +
//   -> Prints prefix label for key release event to console.
// -------------------------------------------------------
//                 KeyEvent.getKeyText(e.getKeyCode()));
//   -> Prints human-readable text of the released key code.
// -------------------------------------------------------
//     }
//   -> Closes keyReleased method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that keyTyped overrides a method from KeyListener.
// -------------------------------------------------------
//     public void keyTyped(KeyEvent e) {
//   -> Invoked when a Unicode character key is typed (press + release producing a character).
// -------------------------------------------------------
//         System.out.println("Key Typed: " + e.getKeyChar());
//   -> Prints typed character e.getKeyChar() to console.
// -------------------------------------------------------
//     }
//   -> Closes keyTyped method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowOpened overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowOpened(WindowEvent e) {
//   -> Invoked the first time the window is made visible.
// -------------------------------------------------------
//         System.out.println("Window opened.");
//   -> Logs window opening to console.
// -------------------------------------------------------
//     }
//   -> Closes windowOpened method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowClosing overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowClosing(WindowEvent e) {
//   -> Invoked when user attempts to close window via window title bar close button.
// -------------------------------------------------------
//         System.out.println("Window closing.");
//   -> Logs window closing attempt to console.
// -------------------------------------------------------
//         int choice = JOptionPane.showConfirmDialog(
//   -> Opens a Yes/No confirmation dialog asking user whether to close the application.
// -------------------------------------------------------
//                 this,
//   -> Sets parent frame of the confirmation dialog to this JFrame.
// -------------------------------------------------------
//                 "Do you want to close the application?",
//   -> Prompt question displayed inside dialog.
// -------------------------------------------------------
//                 "Confirm Exit",
//   -> Title bar text of the confirmation dialog.
// -------------------------------------------------------
//                 JOptionPane.YES_NO_OPTION
//   -> Configures dialog buttons to Yes and No.
// -------------------------------------------------------
//         );
//   -> Ends showConfirmDialog call and assigns selected option to choice.
// -------------------------------------------------------
//         if (choice == JOptionPane.YES_OPTION) {
//   -> Checks if user clicked Yes.
// -------------------------------------------------------
//             dispose();
//   -> Disposes the frame and closes the window.
// -------------------------------------------------------
//         }
//   -> Closes YES_OPTION check block.
// -------------------------------------------------------
//     }
//   -> Closes windowClosing method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowClosed overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowClosed(WindowEvent e) {
//   -> Invoked after the window has been closed via dispose().
// -------------------------------------------------------
//         System.out.println("Window closed.");
//   -> Logs final window closed state to console.
// -------------------------------------------------------
//     }
//   -> Closes windowClosed method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowIconified overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowIconified(WindowEvent e) {
//   -> Invoked when window is minimized (iconified) to the taskbar/dock.
// -------------------------------------------------------
//         System.out.println("Window minimized.");
//   -> Logs window minimization to console.
// -------------------------------------------------------
//     }
//   -> Closes windowIconified method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowDeiconified overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowDeiconified(WindowEvent e) {
//   -> Invoked when window is restored from minimized state back to normal/maximized.
// -------------------------------------------------------
//         System.out.println("Window restored.");
//   -> Logs window restoration to console.
// -------------------------------------------------------
//     }
//   -> Closes windowDeiconified method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowActivated overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowActivated(WindowEvent e) {
//   -> Invoked when window becomes the active focused window.
// -------------------------------------------------------
//         System.out.println("Window activated.");
//   -> Logs window activation to console.
// -------------------------------------------------------
//     }
//   -> Closes windowActivated method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowDeactivated overrides a method from WindowListener.
// -------------------------------------------------------
//     public void windowDeactivated(WindowEvent e) {
//   -> Invoked when window loses active focus to another window/app.
// -------------------------------------------------------
//         System.out.println("Window deactivated.");
//   -> Logs window deactivation to console.
// -------------------------------------------------------
//     }
//   -> Closes windowDeactivated method.
// -------------------------------------------------------
//     @Override
//   -> Indicates that windowStateChanged overrides a method from WindowStateListener.
// -------------------------------------------------------
//     public void windowStateChanged(WindowEvent e) {
//   -> Invoked whenever the window state changes (e.g., minimized, restored, maximized).
// -------------------------------------------------------
//         int state = e.getNewState();
//   -> Retrieves bitmask of the new window state.
// -------------------------------------------------------
//         if ((state & JFrame.ICONIFIED) != 0) {
//   -> Checks bitwise whether ICONIFIED flag is set in new state (window minimized).
// -------------------------------------------------------
//             System.out.println("State: Minimized");
//   -> Logs minimized state transition.
// -------------------------------------------------------
//         } else if ((e.getOldState() & JFrame.ICONIFIED) != 0) {
//   -> Checks if previous state was ICONIFIED and new state is not (window restored).
// -------------------------------------------------------
//             System.out.println("State: Restored from minimized");
//   -> Logs restored-from-minimized state transition.
// -------------------------------------------------------
//         } else {
//   -> Handles other window state transitions (such as maximize or normal).
// -------------------------------------------------------
//             System.out.println("Window state changed.");
//   -> Logs generic window state change.
// -------------------------------------------------------
//         }
//   -> Closes state check if-else chain.
// -------------------------------------------------------
//     }
//   -> Closes windowStateChanged method.
// -------------------------------------------------------
//     public static void main(String[] args) {
//   -> Application entry point.
// -------------------------------------------------------
//         SwingUtilities.invokeLater(() -> new DesktopMonitor());
//   -> Schedules DesktopMonitor creation on the Swing Event Dispatch Thread (EDT).
// -------------------------------------------------------
//     }
//   -> Closes main method.
// -------------------------------------------------------
// }
//   -> Closes DesktopMonitor class.
// -------------------------------------------------------

// ================================================================================
// 2. SUMMARY
// ================================================================================
//
// This Java Swing desktop utility (`DesktopMonitor`) extends `JFrame` and
// implements `KeyListener`, `WindowListener`, and `WindowStateListener` to track
// keyboard inputs, window lifecycle actions, and window state transitions:
//
// - UI & Listener Setup (Constructor): Creates a 500x300 centered window with
//   `DO_NOTHING_ON_CLOSE`, embeds a read-only `JTextArea` inside a `JScrollPane`,
//   attaches `KeyListener`, `WindowListener`, and `WindowStateListener`, sets
//   focusable/visible, and prints startup instructions.
// - Keyboard Events (`KeyListener`):
//   * `keyPressed`: Prints key name via `KeyEvent.getKeyText(e.getKeyCode())`;
//     if `VK_ESCAPE`, logs message and calls `dispose()`.
//   * `keyReleased`: Prints key name on key release.
//   * `keyTyped`: Prints character via `e.getKeyChar()`.
// - Window Lifecycle Events (`WindowListener`): Logs `windowOpened`,
//   `windowClosing` (prompts Yes/No confirmation dialog before calling `dispose()`),
//   `windowClosed`, `windowIconified` (minimized), `windowDeiconified` (restored),
//   `windowActivated`, and `windowDeactivated`.
// - Window State Events (`WindowStateListener`): Inspects `e.getNewState()` and
//   `e.getOldState()` against `JFrame.ICONIFIED` to detect minimization, restoration,
//   or other state changes.
// - `main()`: Launches `new DesktopMonitor()` safely on the Swing EDT via
//   `SwingUtilities.invokeLater(...)`.

// ================================================================================
// 3. STEP-BY-STEP ITERATION WITH VISUAL BOXES
// ================================================================================
//
// Sample Interaction Flow:
//   Step 1: main() schedules DesktopMonitor on EDT -> window opens & activates
//   Step 2: User presses 'A' key -> keyPressed, keyTyped, keyReleased fire
//   Step 3: User minimizes window -> windowIconified & windowStateChanged fire
//   Step 4: User restores window -> windowStateChanged & windowDeiconified fire
//   Step 5: User presses ESC key -> keyPressed sees VK_ESCAPE -> dispose() -> windowClosed
//
// --------------------------------------------------------------------------------
// STEP 1: Startup & Window Open (SwingUtilities.invokeLater)
// --------------------------------------------------------------------------------
// State: visible=true | focusable=true | closeOp=DO_NOTHING_ON_CLOSE | state=NORMAL
// Console Output:
//   Window opened.
//   Window activated.
//
// +------------------------------------------------------------------------+
// | Desktop Event Monitor                                              [_][x]|
// +------------------------------------------------------------------------+
// | Application started.                                                   |
// | Press any key to monitor keyboard input.                               |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 2: Key Press & Release ('A')
// --------------------------------------------------------------------------------
// Event Sequence:
//   1) keyPressed(VK_A)   -> Console: Key Pressed: A
//   2) keyTyped('A')      -> Console: Key Typed: A
//   3) keyReleased(VK_A)  -> Console: Key Released: A
// State: window=ACTIVE/FOCUSED | lastKey="A"
//
// +------------------------------------------------------------------------+
// | Console Log: Key Pressed: A -> Key Typed: A -> Key Released: A         |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 3: User Minimizes Window
// --------------------------------------------------------------------------------
// Event Sequence:
//   - windowIconified()    -> Console: Window minimized.
//   - windowStateChanged() -> newState has JFrame.ICONIFIED -> Console: State: Minimized
// State: windowState=ICONIFIED (minimized to taskbar)
//
// +------------------------------------------------------------------------+
// | Taskbar: [ Desktop Event Monitor (Minimized / ICONIFIED) ]             |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 4: User Restores Window from Taskbar
// --------------------------------------------------------------------------------
// Event Sequence:
//   - windowStateChanged() -> oldState had ICONIFIED, newState doesn't -> Console: State: Restored from minimized
//   - windowDeiconified()  -> Console: Window restored.
//   - windowActivated()    -> Console: Window activated.
// State: windowState=NORMAL (restored & active)
//
// +------------------------------------------------------------------------+
// | Desktop Event Monitor                                              [_][x]|
// | [ Restored & Active ]                                                  |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 5: User Presses ESC Key -> Immediate Dispose & Close
// --------------------------------------------------------------------------------
// Event Sequence:
//   - keyPressed(VK_ESCAPE) -> Console: Key Pressed: Escape
//   - e.getKeyCode() == KeyEvent.VK_ESCAPE -> Console: Escape pressed. Closing application.
//   - dispose() runs -> windowClosed() -> Console: Window closed.
// State: window=DISPOSED / CLOSED
//
// +------------------------------------------------------------------------+
// | Status: Window disposed and closed via ESC key.                        |
// +------------------------------------------------------------------------+
