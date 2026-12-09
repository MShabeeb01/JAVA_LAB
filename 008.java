import java.util.Scanner;

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        System.out.print("Enter basic salary: ");
        double basicSalary = sc.nextDouble();

        // Salary components based on basic salary
        double hra = 0.20 * basicSalary;
        double da = 0.10 * basicSalary;
        double pf = 0.12 * basicSalary;

        // Gross and net salary calculations
        double grossSalary = basicSalary + hra + da;
        double netSalary = grossSalary - pf;

        System.out.println("\n--- Salary Details ---");
        System.out.printf("Employee Name: %s%n", name);
        System.out.printf("Basic Salary: %.2f%n", basicSalary);
        System.out.printf("HRA (20%%): %.2f%n", hra);
        System.out.printf("DA (10%%): %.2f%n", da);
        System.out.printf("PF Deduction (12%%): %.2f%n", pf);
        System.out.printf("Gross Salary: %.2f%n", grossSalary);
        System.out.printf("Net Salary: %.2f%n", netSalary);

        sc.close();
    }
}

// ==========================================
// BLOCK-BY-BLOCK CODE SUMMARY
// ==========================================

// Block 1: Import, Class, and Input Setup
// - import java.util.Scanner;
//   Imports Scanner to read input from the keyboard.
// - Scanner sc = new Scanner(System.in);
//   Creates Scanner object 'sc' for reading user values.
// - String name = sc.nextLine();
//   Reads the employee's full name as a String.
// - double basicSalary = sc.nextDouble();
//   Reads the basic salary as a decimal value.

// Block 2: Allowances and Deduction Calculation
// - double hra = 0.20 * basicSalary;
//   Calculates House Rent Allowance as 20% of basic salary.
// - double da = 0.10 * basicSalary;
//   Calculates Dearness Allowance as 10% of basic salary.
// - double pf = 0.12 * basicSalary;
//   Calculates Provident Fund deduction as 12% of basic salary.

// Block 3: Gross and Net Salary Calculation
// - double grossSalary = basicSalary + hra + da;
//   Adds basic salary, HRA, and DA to get gross salary.
// - double netSalary = grossSalary - pf;
//   Subtracts PF deduction from gross salary to get net take-home salary.

// Block 4: Display Output and Cleanup
// - System.out.printf(...);
//   Prints the employee name (%s) and all salary amounts rounded to 2
//   decimal places (%.2f). Use %% to print a literal '%' inside printf.
// - sc.close();
//   Closes the Scanner stream cleanly at the end of main.
