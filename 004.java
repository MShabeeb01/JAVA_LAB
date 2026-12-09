import java.util.Scanner;

class Student {
    String usn;
    String name;
    int age;
    String phoneNumber;
    String mailId;
    double cgpa;

    Student(String usn, String name, int age, String phoneNumber, String mailId, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.mailId = mailId;
        this.cgpa = cgpa;
        displayAdmissionMessage();
    }

    void displayAdmissionMessage() {
        System.out.println("\n--- Admission Confirmed ---");
        System.out.printf("USN: %s | Name: %s | Age: %d | Phone: %s | Email: %s | CGPA: %.2f%n",usn, name, age, phoneNumber, mailId, cgpa);
    }
}

public class StudentManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[3];

        for (int i = 0; i < students.length; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");

            System.out.print("USN: ");
            String usn = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine(); // Clear newline left by nextInt()

            System.out.print("Phone Number: ");
            String phoneNumber = sc.nextLine();

            System.out.print("Email ID: ");
            String mailId = sc.nextLine();

            System.out.print("CGPA: ");
            double cgpa = sc.nextDouble();
            sc.nextLine(); // Clear newline left by nextDouble()

            students[i] = new Student(usn, name, age, phoneNumber, mailId, cgpa);
        }

        sc.close();
    }
}

