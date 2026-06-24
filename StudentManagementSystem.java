import java.util.Scanner;

public class StudentManagementSystem {

    public static void displayMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Marks");
        System.out.println("2. Display Marks");
        System.out.println("3. Find Highest Marks");
        System.out.println("4. Find Average Marks");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        boolean marksEntered = false;

        while (true) {

            displayMenu();
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter marks of students:");
                    for (int i = 0; i < n; i++) {
                        System.out.print("Student " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }
                    marksEntered = true;
                    break;

                case 2:
                    if (!marksEntered) {
                        System.out.println("Please enter marks first!");
                    } else {
                        System.out.println("\nStudent Marks:");
                        for (int i = 0; i < n; i++) {
                            System.out.println("Student " + (i + 1) + " = " + marks[i]);
                        }
                    }
                    break;

                case 3:
                    if (!marksEntered) {
                        System.out.println("Please enter marks first!");
                    } else {
                        int max = marks[0];

                        for (int i = 1; i < n; i++) {
                            if (marks[i] > max) {
                                max = marks[i];
                            }
                        }

                        System.out.println("Highest Marks = " + max);
                    }
                    break;

                case 4:
                    if (!marksEntered) {
                        System.out.println("Please enter marks first!");
                    } else {
                        int sum = 0;

                        for (int mark : marks) {
                            sum += mark;
                        }

                        double avg = (double) sum / n;
                        System.out.println("Average Marks = " + avg);
                    }
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}