import java.util.Scanner;

// ====================== PERSON (ABSTRACT) ======================
abstract class Person {
    String name;
    String email;

    public Person() {
    }

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public abstract void displayInfo();
}

// ====================== STUDENT CLASS ======================
class Student extends Person {
    int rollNo;
    String course;
    double marks;
    char grade;

    public Student() {
    }

    // Overloaded constructor
    public Student(int rollNo, String name, String email, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    // Method overloading example: multiple display formats
    public void displayInfo(boolean showGrade) {
        displayInfo();
        if (showGrade) {
            System.out.println("Grade: " + grade);
        }
    }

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

    @Override
    public void displayInfo() {
        System.out.println("--------- Student Info ---------");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("--------------------------------");
    }
}

// ====================== INTERFACE ======================
interface RecordActions {
    void addStudent();

    void deleteStudent();

    void updateStudent();

    void searchStudent();

    void viewAllStudents();
}

// ====================== STUDENT MANAGER ======================
class StudentManager implements RecordActions {

    Student[] students = new Student[100];
    int count = 0;
    Scanner sc = new Scanner(System.in);

    private boolean rollExists(int rollNo) {
        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == rollNo)
                return true;
        }
        return false;
    }

    @Override
    public void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (rollExists(roll)) {
            System.out.println("Error: Duplicate roll number. Cannot add student.\n");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students[count++] = new Student(roll, name, email, course, marks);
        System.out.println("Student added successfully.\n");
    }

    @Override
    public void deleteStudent() {
        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {
                students[i] = students[count - 1];
                count--;
                System.out.println("Student deleted successfully.\n");
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    @Override
    public void updateStudent() {
        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {

                System.out.print("Enter new Name: ");
                students[i].name = sc.nextLine();

                System.out.print("Enter new Email: ");
                students[i].email = sc.nextLine();

                System.out.print("Enter new Course: ");
                students[i].course = sc.nextLine();

                System.out.print("Enter new Marks: ");
                students[i].marks = sc.nextDouble();

                students[i].calculateGrade();
                System.out.println("Student updated successfully.\n");

                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    @Override
    public void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {
                students[i].displayInfo();
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    @Override
    public void viewAllStudents() {
        if (count == 0) {
            System.out.println("No student records available.\n");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].displayInfo();
        }
    }
}

// ====================== MAIN APP ======================
public class Assignment2App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("===== Student Management Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    manager.addStudent();
                    break;
                case 2:
                    manager.deleteStudent();
                    break;
                case 3:
                    manager.updateStudent();
                    break;
                case 4:
                    manager.searchStudent();
                    break;
                case 5:
                    manager.viewAllStudents();
                    break;
                case 6:
                    System.out.println("Exiting application...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}
