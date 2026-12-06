import java.util.Scanner;
public class SocialMediaApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your social media message:");
        String message = sc.nextLine();

        StringBuffer buffer = new StringBuffer(message);
        StringBuilder builder = new StringBuilder(message);
        int choice;
        do {
            System.out.println("\n--- SOCIAL MEDIA MESSAGE MANAGER ---");
            System.out.println("1. Display Message");
            System.out.println("2. Append Text");
            System.out.println("3. Insert Text");
            System.out.println("4. Search Word");
            System.out.println("5. Replace Text");
            System.out.println("6. Delete Text");
            System.out.println("7. Performance Comparison");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Message: " + buffer);
                    break;

                case 2:
                    System.out.print("Enter text to append: ");
                    String appendText = sc.nextLine();

                    buffer.append(appendText);
                    builder.append(appendText);

                    System.out.println("Updated Message: " + buffer);
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    int position = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter text to insert: ");
                    String insertText = sc.nextLine();

                    if (position >= 0 && position <= buffer.length()) {
                        buffer.insert(position, insertText);
                        builder.insert(position, insertText);
                        System.out.println("Updated Message: " + buffer);
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter word to search: ");
                    String searchWord = sc.nextLine();

                    int index = buffer.indexOf(searchWord);

                    if (index != -1)
                        System.out.println("Word found at position: " + index);
                    else
                        System.out.println("Word not found.");
                    break;

                case 5:
                    System.out.print("Enter text to replace: ");
                    String oldText = sc.nextLine();

                    System.out.print("Enter new text: ");
                    String newText = sc.nextLine();

                    int start = buffer.indexOf(oldText);

                    if (start != -1) {
                        buffer.replace(start,
                            start + oldText.length(), newText);

                        builder.replace(start,
                            start + oldText.length(), newText);

                        System.out.println("Updated Message: " + buffer);
                    } else {
                        System.out.println("Text not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter text to delete: ");
                    String deleteText = sc.nextLine();

                    int deleteStart = buffer.indexOf(deleteText);

                    if (deleteStart != -1) {
                        buffer.delete(deleteStart,
                            deleteStart + deleteText.length());

                        builder.delete(deleteStart,
                            deleteStart + deleteText.length());

                        System.out.println("Updated Message: " + buffer);
                    } else {
                        System.out.println("Text not found.");
                    }
                    break;

                case 7:
                    int n = 50000;

                    long startTime, endTime;

                    String str = "";

                    startTime = System.nanoTime();

                    for (int i = 0; i < n; i++) {
                        str = str + "A";
                    }

                    endTime = System.nanoTime();

                    long stringTime = endTime - startTime;

                    StringBuffer sb = new StringBuffer();

                    startTime = System.nanoTime();
                    for (int i = 0; i < n; i++) {
                        sb.append("A");
                    }
                    endTime = System.nanoTime();

                    long bufferTime = endTime - startTime;

                    StringBuilder sbd = new StringBuilder();

                    startTime = System.nanoTime();

                    for (int i = 0; i < n; i++) {
                        sbd.append("A");
                    }

                    endTime = System.nanoTime();
                    long builderTime = endTime - startTime;
                    System.out.println("\n--- PERFORMANCE COMPARISON ---");
                    System.out.println("String: " + stringTime + " ns");
                    System.out.println("StringBuffer: " + bufferTime + " ns");
                    System.out.println("StringBuilder: " + builderTime + " ns");

                    break;

                case 8:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}

// ================================================================================
// 1. LINE-BY-LINE EXPLANATION
// ================================================================================

// import java.util.Scanner;
//   -> Imports Scanner class from java.util to read console input from user.
// -------------------------------------------------------
// public class SocialMediaApp {
//   -> Declares public class SocialMediaApp containing the main method.
// -------------------------------------------------------
//     public static void main(String[] args) {
//   -> Main entry point where program execution begins.
// -------------------------------------------------------
//         Scanner sc = new Scanner(System.in);
//   -> Creates Scanner instance sc reading from standard input System.in.
// -------------------------------------------------------
//         System.out.println("Enter your social media message:");
//   -> Prompts user to enter initial social media message text.
// -------------------------------------------------------
//         String message = sc.nextLine();
//   -> Reads full line of text (including spaces) into immutable String message.
// -------------------------------------------------------
//         StringBuffer buffer = new StringBuffer(message);
//   -> Creates thread-safe mutable StringBuffer initialized with message.
// -------------------------------------------------------
//         StringBuilder builder = new StringBuilder(message);
//   -> Creates non-synchronized mutable StringBuilder initialized with message.
// -------------------------------------------------------
//         int choice;
//   -> Declares integer variable choice to store menu selection.
// -------------------------------------------------------
//         do {
//   -> Starts do-while menu loop that repeats until user chooses option 8 (Exit).
// -------------------------------------------------------
//             System.out.println("\n--- SOCIAL MEDIA MESSAGE MANAGER ---");
//   -> Prints menu header banner.
// -------------------------------------------------------
//             System.out.println("1. Display Message");
//   -> Prints option 1.
// -------------------------------------------------------
//             System.out.println("2. Append Text");
//   -> Prints option 2.
// -------------------------------------------------------
//             System.out.println("3. Insert Text");
//   -> Prints option 3.
// -------------------------------------------------------
//             System.out.println("4. Search Word");
//   -> Prints option 4.
// -------------------------------------------------------
//             System.out.println("5. Replace Text");
//   -> Prints option 5.
// -------------------------------------------------------
//             System.out.println("6. Delete Text");
//   -> Prints option 6.
// -------------------------------------------------------
//             System.out.println("7. Performance Comparison");
//   -> Prints option 7.
// -------------------------------------------------------
//             System.out.println("8. Exit");
//   -> Prints option 8.
// -------------------------------------------------------
//             System.out.print("Enter your choice: ");
//   -> Prompts user to enter a menu choice number.
// -------------------------------------------------------
//             choice = sc.nextInt();
//   -> Reads integer menu choice into choice.
// -------------------------------------------------------
//             sc.nextLine();
//   -> Consumes leftover newline character after sc.nextInt() before next nextLine() call.
// -------------------------------------------------------
//             switch (choice) {
//   -> Branches execution based on menu selection choice.
// -------------------------------------------------------
//                 case 1:
//   -> Handles choice 1 (Display Message).
// -------------------------------------------------------
//                     System.out.println("Message: " + buffer);
//   -> Prints current contents of buffer.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block back to do-while check.
// -------------------------------------------------------
//                 case 2:
//   -> Handles choice 2 (Append Text).
// -------------------------------------------------------
//                     System.out.print("Enter text to append: ");
//   -> Prompts user for text to add at the end of the message.
// -------------------------------------------------------
//                     String appendText = sc.nextLine();
//   -> Reads text to append into appendText.
// -------------------------------------------------------
//                     buffer.append(appendText);
//   -> Appends appendText to the end of StringBuffer buffer.
// -------------------------------------------------------
//                     builder.append(appendText);
//   -> Appends appendText to the end of StringBuilder builder.
// -------------------------------------------------------
//                     System.out.println("Updated Message: " + buffer);
//   -> Prints updated message from buffer.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block.
// -------------------------------------------------------
//                 case 3:
//   -> Handles choice 3 (Insert Text).
// -------------------------------------------------------
//                     System.out.print("Enter position: ");
//   -> Prompts user for 0-based index position where text should be inserted.
// -------------------------------------------------------
//                     int position = sc.nextInt();
//   -> Reads insertion index into position.
// -------------------------------------------------------
//                     sc.nextLine();
//   -> Consumes leftover newline character after sc.nextInt().
// -------------------------------------------------------
//                     System.out.print("Enter text to insert: ");
//   -> Prompts user for text string to insert.
// -------------------------------------------------------
//                     String insertText = sc.nextLine();
//   -> Reads text to insert into insertText.
// -------------------------------------------------------
//                     if (position >= 0 && position <= buffer.length()) {
//   -> Validates that position is within valid range [0, current length].
// -------------------------------------------------------
//                         buffer.insert(position, insertText);
//   -> Inserts insertText into buffer at index position.
// -------------------------------------------------------
//                         builder.insert(position, insertText);
//   -> Inserts insertText into builder at index position.
// -------------------------------------------------------
//                         System.out.println("Updated Message: " + buffer);
//   -> Prints updated message after insertion.
// -------------------------------------------------------
//                     } else {
//   -> Executes when position is negative or greater than buffer.length().
// -------------------------------------------------------
//                         System.out.println("Invalid position!");
//   -> Prints invalid position error message.
// -------------------------------------------------------
//                     }
//   -> Closes position validation if-else block.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block.
// -------------------------------------------------------
//                 case 4:
//   -> Handles choice 4 (Search Word).
// -------------------------------------------------------
//                     System.out.print("Enter word to search: ");
//   -> Prompts user for search word/substring.
// -------------------------------------------------------
//                     String searchWord = sc.nextLine();
//   -> Reads target word into searchWord.
// -------------------------------------------------------
//                     int index = buffer.indexOf(searchWord);
//   -> Searches buffer for first occurrence of searchWord and returns index (or -1 if absent).
// -------------------------------------------------------
//                     if (index != -1)
//   -> Checks if searchWord was found (index >= 0).
// -------------------------------------------------------
//                         System.out.println("Word found at position: " + index);
//   -> Prints 0-based starting index of found word.
// -------------------------------------------------------
//                     else
//   -> Executes when index == -1 (word not found).
// -------------------------------------------------------
//                         System.out.println("Word not found.");
//   -> Prints not-found message.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block.
// -------------------------------------------------------
//                 case 5:
//   -> Handles choice 5 (Replace Text).
// -------------------------------------------------------
//                     System.out.print("Enter text to replace: ");
//   -> Prompts user for substring to replace.
// -------------------------------------------------------
//                     String oldText = sc.nextLine();
//   -> Reads target substring into oldText.
// -------------------------------------------------------
//                     System.out.print("Enter new text: ");
//   -> Prompts user for replacement text.
// -------------------------------------------------------
//                     String newText = sc.nextLine();
//   -> Reads replacement string into newText.
// -------------------------------------------------------
//                     int start = buffer.indexOf(oldText);
//   -> Finds starting index of first occurrence of oldText in buffer (-1 if not found).
// -------------------------------------------------------
//                     if (start != -1) {
//   -> Proceeds with replacement if oldText exists in buffer.
// -------------------------------------------------------
//                         buffer.replace(start,
//   -> Starts replacing characters in buffer from start index...
// -------------------------------------------------------
//                             start + oldText.length(), newText);
//   -> ...up to (start + oldText.length()) with newText.
// -------------------------------------------------------
//                         builder.replace(start,
//   -> Starts replacing characters in builder from start index...
// -------------------------------------------------------
//                             start + oldText.length(), newText);
//   -> ...up to (start + oldText.length()) with newText.
// -------------------------------------------------------
//                         System.out.println("Updated Message: " + buffer);
//   -> Prints updated message after replacement.
// -------------------------------------------------------
//                     } else {
//   -> Executes when oldText is not present in buffer.
// -------------------------------------------------------
//                         System.out.println("Text not found.");
//   -> Prints text-not-found message.
// -------------------------------------------------------
//                     }
//   -> Closes replacement if-else block.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block.
// -------------------------------------------------------
//                 case 6:
//   -> Handles choice 6 (Delete Text).
// -------------------------------------------------------
//                     System.out.print("Enter text to delete: ");
//   -> Prompts user for substring to remove.
// -------------------------------------------------------
//                     String deleteText = sc.nextLine();
//   -> Reads substring to delete into deleteText.
// -------------------------------------------------------
//                     int deleteStart = buffer.indexOf(deleteText);
//   -> Finds starting index of first occurrence of deleteText in buffer (-1 if not found).
// -------------------------------------------------------
//                     if (deleteStart != -1) {
//   -> Proceeds with deletion if deleteText is found.
// -------------------------------------------------------
//                         buffer.delete(deleteStart,
//   -> Deletes characters from buffer starting at deleteStart...
// -------------------------------------------------------
//                             deleteStart + deleteText.length());
//   -> ...up to (deleteStart + deleteText.length()).
// -------------------------------------------------------
//                         builder.delete(deleteStart,
//   -> Deletes characters from builder starting at deleteStart...
// -------------------------------------------------------
//                             deleteStart + deleteText.length());
//   -> ...up to (deleteStart + deleteText.length()).
// -------------------------------------------------------
//                         System.out.println("Updated Message: " + buffer);
//   -> Prints updated message after deletion.
// -------------------------------------------------------
//                     } else {
//   -> Executes when deleteText is not found in buffer.
// -------------------------------------------------------
//                         System.out.println("Text not found.");
//   -> Prints text-not-found message.
// -------------------------------------------------------
//                     }
//   -> Closes deletion if-else block.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block.
// -------------------------------------------------------
//                 case 7:
//   -> Handles choice 7 (Performance Comparison across String, StringBuffer, StringBuilder).
// -------------------------------------------------------
//                     int n = 50000;
//   -> Sets iteration count n to 50,000 concatenations/appends.
// -------------------------------------------------------
//                     long startTime, endTime;
//   -> Declares high-resolution nanosecond timing variables.
// -------------------------------------------------------
//                     String str = "";
//   -> Initializes empty immutable String str for concatenation benchmark.
// -------------------------------------------------------
//                     startTime = System.nanoTime();
//   -> Records start timestamp in nanoseconds before String loop.
// -------------------------------------------------------
//                     for (int i = 0; i < n; i++) {
//   -> Loops 50,000 times to concatenate "A" onto str.
// -------------------------------------------------------
//                         str = str + "A";
//   -> Concatenates "A" to str (creates new String objects repeatedly).
// -------------------------------------------------------
//                     }
//   -> Closes String concatenation loop.
// -------------------------------------------------------
//                     endTime = System.nanoTime();
//   -> Records end timestamp in nanoseconds after String loop.
// -------------------------------------------------------
//                     long stringTime = endTime - startTime;
//   -> Computes elapsed time in nanoseconds for String concatenation.
// -------------------------------------------------------
//                     StringBuffer sb = new StringBuffer();
//   -> Creates empty StringBuffer sb for thread-safe append benchmark.
// -------------------------------------------------------
//                     startTime = System.nanoTime();
//   -> Records start timestamp before StringBuffer loop.
// -------------------------------------------------------
//                     for (int i = 0; i < n; i++) {
//   -> Loops 50,000 times appending "A" to sb.
// -------------------------------------------------------
//                         sb.append("A");
//   -> Appends "A" in-place to StringBuffer sb.
// -------------------------------------------------------
//                     }
//   -> Closes StringBuffer append loop.
// -------------------------------------------------------
//                     endTime = System.nanoTime();
//   -> Records end timestamp after StringBuffer loop.
// -------------------------------------------------------
//                     long bufferTime = endTime - startTime;
//   -> Computes elapsed time in nanoseconds for StringBuffer.
// -------------------------------------------------------
//                     StringBuilder sbd = new StringBuilder();
//   -> Creates empty StringBuilder sbd for unsynchronized append benchmark.
// -------------------------------------------------------
//                     startTime = System.nanoTime();
//   -> Records start timestamp before StringBuilder loop.
// -------------------------------------------------------
//                     for (int i = 0; i < n; i++) {
//   -> Loops 50,000 times appending "A" to sbd.
// -------------------------------------------------------
//                         sbd.append("A");
//   -> Appends "A" in-place to StringBuilder sbd.
// -------------------------------------------------------
//                     }
//   -> Closes StringBuilder append loop.
// -------------------------------------------------------
//                     endTime = System.nanoTime();
//   -> Records end timestamp after StringBuilder loop.
// -------------------------------------------------------
//                     long builderTime = endTime - startTime;
//   -> Computes elapsed time in nanoseconds for StringBuilder.
// -------------------------------------------------------
//                     System.out.println("\n--- PERFORMANCE COMPARISON ---");
//   -> Prints benchmark results header.
// -------------------------------------------------------
//                     System.out.println("String: " + stringTime + " ns");
//   -> Prints elapsed nanoseconds for String concatenation.
// -------------------------------------------------------
//                     System.out.println("StringBuffer: " + bufferTime + " ns");
//   -> Prints elapsed nanoseconds for StringBuffer append.
// -------------------------------------------------------
//                     System.out.println("StringBuilder: " + builderTime + " ns");
//   -> Prints elapsed nanoseconds for StringBuilder append.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block.
// -------------------------------------------------------
//                 case 8:
//   -> Handles choice 8 (Exit).
// -------------------------------------------------------
//                     System.out.println("Exiting application...");
//   -> Prints exit message.
// -------------------------------------------------------
//                     break;
//   -> Exits switch block; do-while loop terminates since choice == 8.
// -------------------------------------------------------
//                 default:
//   -> Handles any menu choice outside 1..8.
// -------------------------------------------------------
//                     System.out.println("Invalid choice!");
//   -> Prints invalid choice error message.
// -------------------------------------------------------
//             }
//   -> Closes switch statement.
// -------------------------------------------------------
//         } while (choice != 8);
//   -> Repeats loop while choice is not 8.
// -------------------------------------------------------
//         sc.close();
//   -> Closes Scanner stream sc before exiting main.
// -------------------------------------------------------
//     }
//   -> Closes main method.
// -------------------------------------------------------
// }
//   -> Closes SocialMediaApp class.
// -------------------------------------------------------

// ================================================================================
// 2. SUMMARY
// ================================================================================
//
// This Java console application (`SocialMediaApp`) demonstrates text editing
// operations and compares `String`, `StringBuffer`, and `StringBuilder` over
// repeated modifications using `System.nanoTime()`:
//
// - Initialization: Reads initial `message` as a `String` and wraps it in both
//   a synchronized `StringBuffer` (`buffer`) and non-synchronized `StringBuilder`
//   (`builder`).
// - Menu Operations (`do-while` + `switch`, choices 1..8):
//   * Choice 1 (Display): Prints current `buffer` text.
//   * Choice 2 (Append): Appends `appendText` to both `buffer` and `builder`.
//   * Choice 3 (Insert): Validates `0 <= position <= buffer.length()`, then
//     inserts `insertText` into both `buffer` and `builder`.
//   * Choice 4 (Search): Finds first index of `searchWord` via `indexOf()` and
//     prints index or `"Word not found."`.
//   * Choice 5 (Replace): Locates `oldText` via `indexOf()` and replaces
//     `[start, start + oldText.length())` with `newText` in both `buffer` and `builder`.
//   * Choice 6 (Delete): Locates `deleteText` via `indexOf()` and removes
//     `[deleteStart, deleteStart + deleteText.length())` from both `buffer` and `builder`.
//   * Choice 7 (Performance Comparison): Runs `n = 50000` iterations appending/
//     concatenating `"A"` on `String` (`str = str + "A"`), `StringBuffer` (`sb.append("A")`),
//     and `StringBuilder` (`sbd.append("A")`), printing elapsed time in nanoseconds.
//   * Choice 8 (Exit): Prints exit message and closes `Scanner`.

// ================================================================================
// 3. STEP-BY-STEP ITERATION WITH VISUAL BOXES
// ================================================================================
//
// Sample Run:
//   Initial message : "Hello world"
//   Op 1: Choice 2 (Append)  -> appendText = "!"
//   Op 2: Choice 3 (Insert)  -> position = 6, insertText = "java "
//   Op 3: Choice 4 (Search)  -> searchWord = "java"
//   Op 4: Choice 5 (Replace) -> oldText = "world", newText = "devs"
//   Op 5: Choice 6 (Delete)  -> deleteText = "!"
//   Op 6: Choice 7 (Performance Comparison with n = 50000)
//   Op 7: Choice 8 (Exit)
//
// --------------------------------------------------------------------------------
// STEP 1: Initial State (message = "Hello world")
// --------------------------------------------------------------------------------
// Vars: message="Hello world" | buffer="Hello world" (len=11) | builder="Hello world"
//
// +------------------------------------------------------------------------+
// | Index:  0   1   2   3   4   5   6   7   8   9  10                      |
// | Char: [ H | e | l | l | o |   | w | o | r | l | d ]                  |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 2: Choice 2 - Append "!"
// --------------------------------------------------------------------------------
// - buffer.append("!") & builder.append("!") -> "Hello world!" (len=12).
// Vars: appendText="!" | buffer="Hello world!" (len=12)
//
// +------------------------------------------------------------------------+
// | Index:  0   1   2   3   4   5   6   7   8   9  10  11                  |
// | Char: [ H | e | l | l | o |   | w | o | r | l | d | ! ]              |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 3: Choice 3 - Insert "java " at position = 6
// --------------------------------------------------------------------------------
// - Check: 0 <= 6 <= 12 is true.
// - Inserts "java " (len=5) at index 6; "world!" shifts right by 5 slots.
// Vars: position=6 | insertText="java " | buffer="Hello java world!" (len=17)
//
// +------------------------------------------------------------------------+
// | Index:  0   1   2   3   4   5   6   7   8   9  10  11  12  13  14  15  16|
// | Char: [ H | e | l | l | o |   | j | a | v | a |   | w | o | r | l | d | !]|
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 4: Choice 4 - Search "java" & Choice 5 - Replace "world" -> "devs"
// --------------------------------------------------------------------------------
// - Search "java": buffer.indexOf("java") -> index = 6 -> prints "Word found at position: 6".
// - Replace "world" (len=5, starting at index 11, end=16) with "devs" (len=4):
//   buffer.replace(11, 16, "devs") -> "Hello java devs!" (len=16).
// Vars: index=6 | start=11 | oldText="world" | newText="devs" | buffer="Hello java devs!"
//
// +------------------------------------------------------------------------+
// | Index:  0   1   2   3   4   5   6   7   8   9  10  11  12  13  14  15  |
// | Char: [ H | e | l | l | o |   | j | a | v | a |   | d | e | v | s | ! ]|
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 5: Choice 6 - Delete "!" & Choice 7 - Performance (n = 50000)
// --------------------------------------------------------------------------------
// - Delete "!": deleteStart=15, end=16 -> buffer.delete(15, 16) -> "Hello java devs" (len=15).
// - Choice 7 (n=50000): measures ns for String (+=), StringBuffer (append),
//   and StringBuilder (append); StringBuilder/StringBuffer are dramatically faster
//   than immutable String concatenation in a loop.
// Vars: deleteStart=15 | buffer="Hello java devs" (len=15) | n=50000
//
// +------------------------------------------------------------------------+
// | StringBuilder / StringBuffer (in-place mutable)  <<  String (immutable)|
// | Faster performance over 50,000 iterations                             |
// +------------------------------------------------------------------------+
//
// --------------------------------------------------------------------------------
// STEP 6: Choice 8 - Exit
// --------------------------------------------------------------------------------
// - Prints "Exiting application...", do-while stops (choice == 8), sc.close() runs.
// Vars: choice=8
//
// Program Status: [ Terminated cleanly ]
