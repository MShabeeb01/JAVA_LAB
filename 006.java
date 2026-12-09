class VehicleCounting extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Vehicle Counting: " + (i * 10) + " vehicles detected");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Vehicle counting interrupted");
            }
        }
    }
}

class SignalTiming extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Signal Timing: Signal cycle " + i + " is active");
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Signal timing interrupted");
            }
        }
    }
}

class EmergencyDetection extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Emergency Detection: Checking for emergency vehicles");

            if (i == 3) {
                System.out.println("Emergency Detection: Emergency vehicle detected!");
            }

            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                System.out.println("Emergency detection interrupted");
            }
        }
    }
}

public class SmartTrafficControl {

    public static void main(String[] args) {

        VehicleCounting vehicle = new VehicleCounting();
        SignalTiming signal = new SignalTiming();
        EmergencyDetection emergency = new EmergencyDetection();

        // Start all activities simultaneously
        vehicle.start();
        signal.start();
        emergency.start();

        System.out.println("Traffic Control Centre Started");
    }
}

// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: VehicleCounting Thread Class
// - class VehicleCounting extends Thread
//   Creates a worker thread for counting vehicles independently.
// - run()
//   Loops 5 times, prints vehicle count (10, 20, 30, 40, 50), and pauses
//   for 1000 ms (1 second) using Thread.sleep() inside a try-catch block.

// Block 2: SignalTiming Thread Class
// - class SignalTiming extends Thread
//   Creates a separate thread to manage traffic signal cycles.
// - run()
//   Loops 5 times, prints the active signal cycle (1 to 5), and pauses
//   for 1500 ms (1.5 seconds) between cycles.

// Block 3: EmergencyDetection Thread Class
// - class EmergencyDetection extends Thread
//   Creates a thread that monitors for emergency vehicles independently.
// - run()
//   Loops 5 times, checks for emergency vehicles, triggers an alert when
//   i == 3, and pauses for 1200 ms (1.2 seconds) per check.

// Block 4: Main Class and Thread Execution
// - public class SmartTrafficControl and main(String[] args)
//   Entry point where the traffic control simulation begins.
// - vehicle, signal, emergency objects
//   Instantiate the three independent Thread subclasses.
// - .start() calls
//   Launch each thread concurrently so run() executes in parallel rather
//   than sequentially, then print "Traffic Control Centre Started".
