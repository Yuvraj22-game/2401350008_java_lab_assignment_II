import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Assignment3App.java
 * Single-file implementation for:
 * "Exception Handling, Multithreading, and Wrapper Classes"
 *
 * Implements:
 * - Custom exception (StudentNotFoundException)
 * - try-catch-finally usage
 * - Loader thread to simulate loading
 * - Wrapper classes: Integer, Double (valueOf, autoboxing)
 * - ArrayList for student storage
 *
 * Reference: Java Lab Manual (Assignment 3).
 * :contentReference[oaicite:1]{index=1}
 */
public class Assignment3App {

    // ---------------- Custom Exception ----------------
    static class StudentNotFoundException extends Exception {
        public StudentNotFoundException(String message) {
            super(message);
        }
    }

    // ---------------- Loader Thread ----------------
    // Simulates a loading/progress indicator while expensive operations run.
    static class Loader implements Runnable {
        private final String message;
        private final long durationMs;

        public Loader(String message, long durationMs) {
            this.message = message;
            this.durationMs = durationMs;
        }

        @Override
        public void run() {
            long end = System.currentTimeMillis() + durationMs;
            System.out.print(message);
            try {
                while (System.currentTimeMillis() < end) {
                    System.out.print(".");
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                // Respect interruption; stop loader
            }
            System.out.println(" done.");
        }
    }

    // ---------------- Student Class ----------------
    static class Student {
        // Use wrapper types to demonstrate wrapper classes and autoboxing
        private Integer rollNo; // Integer wrapper
        private String name;
        private String email;
        private String course;
        private Double marks; // Double wrapper
        private char grade;

        public Student(Integer rollNo, String name, String email, String course, Double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.email = email;
            this.course = course;
            this.marks = marks;
            calculateGrade();
        }

        public Integer getRollNo() {
            return rollNo;
        }

        public String getName() {
            return name;
        }

        public Double getMarks() {
            return marks;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setCourse(String course) {
            this.course = course;
        }

        public void setMarks(Double marks) {
            this.marks = marks;
            calculateGrade();
        }

        public void calculateGrade() {
            // marks is Double (wrapper). unboxing happens automatically.
            double m = (marks == null) ? 0.0 : marks.doubleValue();
            if (m >= 90)
                grade = 'A';
            else if (m >= 75)
                grade = 'B';
            else if (m >= 60)
                grade = 'C';
            else
                grade = 'D';
        }

        public void displayDetails() {
            System.out.println("----- Student Details -----");
            System.out.println("Roll No : " + rollNo);
            System.out.println("Name    : " + name);
            System.out.println("Email   : " + email);
            System.out.println("Course  : " + course);
            System.out.println("Marks   : " + marks);
            System.out.println("Grade   : " + grade);
            System.out.println("---------------------------");
        }
    }

    // ---------------- Student Manager ----------------
    static class StudentManager {
        private final ArrayList<Student> students = new ArrayList<>();
        private final Scanner sc;

        public StudentManager(Scanner sc) {
            this.sc = sc;
        }

        // Add student with validation. Demonstrates try-catch, wrapper usage.
        public void addStudent() {
            try {
                System.out.print("Enter Roll No (integer): ");
                // Using Integer.valueOf to demonstrate wrapper conversion
                Integer roll = Integer.valueOf(sc.nextLine().trim());

                if (findByRoll(roll) != null) {
                    System.out.println("Error: Duplicate roll number. Aborting add.");
                    return;
                }

                System.out.print("Enter Name: ");
                String name = sc.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Error: Name cannot be empty.");
                    return;
                }

                System.out.print("Enter Email: ");
                String email = sc.nextLine().trim();
                if (email.isEmpty()) {
                    System.out.println("Error: Email cannot be empty.");
                    return;
                }

                System.out.print("Enter Course: ");
                String course = sc.nextLine().trim();
                if (course.isEmpty()) {
                    System.out.println("Error: Course cannot be empty.");
                    return;
                }

                System.out.print("Enter Marks (0 - 100): ");
                // Use Double.valueOf to show wrapper usage; validate range
                Double marks = Double.valueOf(sc.nextLine().trim());
                if (marks < 0.0 || marks > 100.0) {
                    System.out.println("Error: Marks must be between 0 and 100.");
                    return;
                }

                // Simulate loading using Loader thread
                Thread loader = new Thread(new Loader("Adding student", 1500));
                loader.start();

                // Simulate work - join loader so it completes before continuing
                try {
                    loader.join();
                } catch (InterruptedException e) {
                    // ignore
                }

                // Autoboxing occurs when we pass primitive types or use wrappers directly
                Student s = new Student(roll, name, email, course, marks);
                students.add(s); // autoboxing not needed here; using wrappers already

                System.out.println("Student added successfully.");

            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number format: " + nfe.getMessage());
            } catch (InputMismatchException ime) {
                System.out.println("Input type mismatch. " + ime.getMessage());
                sc.nextLine(); // clear
            } catch (Exception e) {
                System.out.println("Unexpected error while adding student: " + e.getMessage());
            }
        }

        // Find student by roll, returns null if not found
        private Student findByRoll(Integer roll) {
            for (Student s : students) {
                if (s.getRollNo().equals(roll))
                    return s;
            }
            return null;
        }

        // Search and display. Demonstrates throwing a custom checked exception
        public void searchStudent() {
            try {
                System.out.print("Enter Roll No to search: ");
                Integer roll = Integer.valueOf(sc.nextLine().trim());
                Student s = findByRoll(roll);
                if (s == null)
                    throw new StudentNotFoundException("Student with roll " + roll + " not found.");
                s.displayDetails();
            } catch (NumberFormatException e) {
                System.out.println("Invalid roll number format.");
            } catch (StudentNotFoundException snfe) {
                System.out.println("Error: " + snfe.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        // Delete student with exception handling
        public void deleteStudent() {
            try {
                System.out.print("Enter Roll No to delete: ");
                Integer roll = Integer.valueOf(sc.nextLine().trim());
                Student s = findByRoll(roll);
                if (s == null)
                    throw new StudentNotFoundException("Student with roll " + roll + " not found.");
                students.remove(s);
                System.out.println("Student deleted successfully.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid roll number format.");
            } catch (StudentNotFoundException snfe) {
                System.out.println("Error: " + snfe.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        // Display all students
        public void viewAllStudents() {
            if (students.isEmpty()) {
                System.out.println("No student records available.");
                return;
            }
            for (Student s : students) {
                s.displayDetails();
            }
        }

        // Simulate saving to file — uses Loader thread to show responsiveness
        public void saveStudents() {
            Thread loader = new Thread(new Loader("Saving students", 1800));
            loader.start();

            // Simulate saving work (no real file I/O here; demonstration only)
            try {
                loader.join();
                // In a real implementation you'd write to file here using BufferedWriter.
                System.out.println("All student records saved (simulation).");
            } catch (InterruptedException e) {
                System.out.println("Save interrupted.");
            }
        }

        // Update student details with robust validation
        public void updateStudent() {
            try {
                System.out.print("Enter Roll No to update: ");
                Integer roll = Integer.valueOf(sc.nextLine().trim());
                Student s = findByRoll(roll);
                if (s == null)
                    throw new StudentNotFoundException("Student with roll " + roll + " not found.");

                System.out.print("Enter new Name (leave blank to keep): ");
                String name = sc.nextLine().trim();
                if (!name.isEmpty())
                    s.setName(name);

                System.out.print("Enter new Email (leave blank to keep): ");
                String email = sc.nextLine().trim();
                if (!email.isEmpty())
                    s.setEmail(email);

                System.out.print("Enter new Course (leave blank to keep): ");
                String course = sc.nextLine().trim();
                if (!course.isEmpty())
                    s.setCourse(course);

                System.out.print("Enter new Marks (leave blank to keep): ");
                String marksInput = sc.nextLine().trim();
                if (!marksInput.isEmpty()) {
                    Double marks = Double.valueOf(marksInput);
                    if (marks < 0.0 || marks > 100.0) {
                        System.out.println("Marks must be between 0 and 100. Update aborted.");
                        return;
                    }
                    s.setMarks(marks);
                }

                System.out.println("Student updated successfully.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
            } catch (StudentNotFoundException snfe) {
                System.out.println("Error: " + snfe.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    // ---------------- Main Menu ----------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager(sc);

        try {
            while (true) {
                System.out.println("\n===== Enhanced Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. Search Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Update Student");
                System.out.println("5. View All Students");
                System.out.println("6. Save (simulate)");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");

                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("Choice cannot be empty. Try again.");
                    continue;
                }

                int choice;
                try {
                    choice = Integer.parseInt(input); // explicit parsing to demonstrate wrapper usage
                } catch (NumberFormatException e) {
                    System.out.println("Invalid choice. Enter a number between 1 and 7.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        manager.addStudent();
                        break;
                    case 2:
                        manager.searchStudent();
                        break;
                    case 3:
                        manager.deleteStudent();
                        break;
                    case 4:
                        manager.updateStudent();
                        break;
                    case 5:
                        manager.viewAllStudents();
                        break;
                    case 6:
                        manager.saveStudents();
                        break;
                    case 7:
                        System.out.println("Exiting application...");
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } finally {
            // finally ensures resource cleanup message regardless of how loop exits
            System.out.println("Program terminated. Releasing resources.");
            sc.close();
        }
    }
}
