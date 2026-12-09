import java.util.Scanner;

class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void transfer(BankAccount receiver, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new ArithmeticException("Insufficient balance.");
        }

        balance = balance - amount;
        receiver.balance = receiver.balance + amount;

        System.out.println("Transfer successful!");
        System.out.println("Transferred Amount: " + amount);
        System.out.println("Remaining Balance: " + balance);
    }
}

public class OnlineBanking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount sender = new BankAccount(1001, 5000);
        BankAccount receiver = new BankAccount(1002, 2000);

        try {
            System.out.print("Enter receiver account number: ");
            int accNo = sc.nextInt();

            if (accNo != receiver.accountNumber) {
                throw new Exception("Invalid account number.");
            }

            System.out.print("Enter amount to transfer: ");
            double amount = sc.nextDouble();

            sender.transfer(receiver, amount);
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter valid numeric input.");
        }

        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        finally {
            System.out.println("Transaction process completed.");
            sc.close();
        }
    }
}

// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: BankAccount Class and Transfer Logic
// - accountNumber and balance
//   Store the account ID and current balance for each BankAccount object.
// - BankAccount(int accountNumber, double balance)
//   Constructor that initializes accountNumber and balance using 'this'.
// - transfer(BankAccount receiver, double amount)
//   Checks if 'amount' is zero/negative (throws IllegalArgumentException)
//   or greater than sender 'balance' (throws ArithmeticException).
//   If valid, deducts 'amount' from sender, adds to receiver, and prints
//   the transferred amount and remaining balance.

// Block 2: Main Class and Account Setup
// - public class OnlineBanking and main(String[] args)
//   Entry point where program execution starts.
// - Scanner sc = new Scanner(System.in);
//   Creates Scanner object 'sc' to read user input from the console.
// - BankAccount sender = new BankAccount(1001, 5000);
// - BankAccount receiver = new BankAccount(1002, 2000);
//   Creates sample sender (account 1001, balance 5000) and receiver
//   (account 1002, balance 2000) accounts.

// Block 3: Input Validation and Try Block
// - int accNo = sc.nextInt();
//   Reads the receiver account number entered by the user.
// - if (accNo != receiver.accountNumber)
//   Throws a general Exception with "Invalid account number." if it does
//   not match receiver's account number (1002).
// - double amount = sc.nextDouble();
//   Reads the transfer amount and calls sender.transfer(receiver, amount).

// Block 4: Catch Blocks for Error Handling
// - catch (java.util.InputMismatchException e)
//   Handles non-numeric input (such as letters instead of numbers).
// - catch (IllegalArgumentException e)
//   Handles invalid transfer amounts (less than or equal to zero).
// - catch (ArithmeticException e)
//   Handles transfers exceeding the sender's available balance.
// - catch (Exception e)
//   Catches remaining exceptions (such as invalid account number).

// Block 5: Finally Block and Cleanup
// - finally
//   Always executes whether an exception occurred or not, printing
//   "Transaction process completed." and closing Scanner 'sc'.
