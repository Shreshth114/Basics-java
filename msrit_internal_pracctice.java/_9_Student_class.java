import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    String phone;
    double percentage;

    // Constructor to initialize the student details
     Student(String usn, String name, String branch, String phone, double percentage) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.phone = phone;
        this.percentage = percentage;
    }

    // Method to display the student details
        void display() {
        System.out.println(usn + "\t" + name + "\t" + branch + "\t" + phone + "\t" + percentage);
    }
}

public class _9_Student_class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of students:");
        int n = sc.nextInt();
        sc.nextLine();                  //! Consume the newline character

        // Array to store student objects
        Student students[] = new Student[n];

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details of student " + (i + 1) + ":");
            System.out.print("USN: ");
            String usn = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Branch: ");
            String branch = sc.nextLine();
            System.out.print("Phone: ");
            String phone = sc.nextLine();
            System.out.print("Percentage: ");
            double percentage = sc.nextDouble();
            sc.nextLine(); // Consume the newline character

            // Create a new student object and add it to the array
            students[i] = new Student(usn, name, branch, phone, percentage);
        }

        // Display student details
        System.out.println("\nUSN\tName\tBranch\tPhone\tPercentage");
        for(int i=0;i<n;i++) {
            students[i].display();
        }

        sc.close();
    }
}