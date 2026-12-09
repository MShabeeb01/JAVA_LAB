import java.util.Scanner;

public class StringOperationsApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // 1. Length
        System.out.println("Length: " + sentence.length());

        // 2. Search word
        System.out.print("Enter a word to search: ");
        String word = sc.nextLine();
        System.out.println("Word found: " + sentence.contains(word));

        // 3. Compare two strings
        System.out.print("Enter another string to compare: ");
        String other = sc.nextLine();
        System.out.println("Strings equal: " + sentence.equals(other));

        // 4. Uppercase
        System.out.println("Uppercase: " + sentence.toUpperCase());

        sc.close();
    }
}

// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: Input Setup
// - Scanner sc = new Scanner(System.in);
//   Creates Scanner object 'sc' to read user input.
// - String sentence = sc.nextLine();
//   Reads the full input sentence.

// Block 2: Length and Word Search
// - sentence.length()
//   Finds total characters in the sentence.
// - sentence.contains(word)
//   Checks if the given word is present (true or false).

// Block 3: String Comparison
// - sentence.equals(other)
//   Checks if the two strings match (true or false).

// Block 4: Uppercase and Close
// - sentence.toUpperCase()
//   Converts the sentence to uppercase.
// - sc.close();
//   Closes Scanner cleanly.
