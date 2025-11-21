import java.util.Scanner;

public class StudentRecordApp {

    // -------------------- STUDENT CLASS --------------------
    static class Student {
        int rollNo;
        String name;
        String course;
        double marks;
        char grade;

        // Default constructor
        public Student() {
        }

        // Parameterized constructor
        public Student(int rollNo, String name, String course, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.course = course;
            this.marks = marks;
            calculateGrade();
        }

        // Take input from user
        public void inputDetails(Scanner sc) {
            System.out.print("Enter Roll No: ");
            this.rollNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            this.name = sc.nextLine();

            System.out.print("Enter Course: ");
            this.course = sc.nextLine();

            System.out.print("Enter Marks: ");
            this.marks = sc.nextDouble();

            calculateGrade();
        }

        // Determine grade based on marks
        public void calculateGrade() {
            if (marks >= 90)
                grade = 'A';
            else if (marks >= 75)
                grade = 'B';
            else if (marks >= 60)
                grade = 'C';
            else
                grade = 'D';
        }

        // Display student details
        public void displayDetails() {
            System.out.println("Roll No: " + rollNo);
            System.out.println("Name: " + name);
            System.out.println("Course: " + course);
            System.out.println("Marks: " + marks);
            System.out.println("Grade: " + grade);
            System.out.println("-------------------");
        }
    }

    // -------------------- MAIN APPLICATION --------------------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;

        while (true) {
            System.out.println("===== Student Record Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();
                    s.inputDetails(sc);
                    students[count++] = s;
                    System.out.println("Student added successfully.\n");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No students to display.\n");
                    } else {
                        for (int i = 0; i < count; i++) {
                            students[i].displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting the application. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}
