import java.io.*;
import java.util.*;

public class CapstoneApp {

    // ---------------- Custom Exception ----------------
    static class StudentNotFoundException extends Exception {
        public StudentNotFoundException(String message) {
            super(message);
        }
    }

    // ---------------- Loader (multithreaded simulation) ----------------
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
                    Thread.sleep(250);
                }
            } catch (InterruptedException ignored) {
            }
            System.out.println(" done.");
        }
    }

    // ---------------- Abstract Person ----------------
    static abstract class Person {
        protected String name;
        protected String email;

        public Person(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public abstract void displayInfo();
    }

    // ---------------- Student (extends Person) ----------------
    static class Student extends Person {
        private int rollNo;
        private String course;
        private double marks;
        private char grade;

        public Student(int rollNo, String name, String email, String course, double marks) {
            super(name, email);
            this.rollNo = rollNo;
            this.course = course;
            this.marks = marks;
            calculateGrade();
        }

        public int getRollNo() {
            return rollNo;
        }

        public double getMarks() {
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

        public void setMarks(double marks) {
            this.marks = marks;
            calculateGrade();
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
            System.out.println("----- Student Info -----");
            System.out.println("Roll No : " + rollNo);
            System.out.println("Name    : " + name);
            System.out.println("Email   : " + email);
            System.out.println("Course  : " + course);
            System.out.println("Marks   : " + marks);
            System.out.println("Grade   : " + grade);
            System.out.println("------------------------");
        }

        public String toCsv() {
            // roll,name,email,course,marks
            return rollNo + "," + escapeCsv(name) + "," + escapeCsv(email) + "," + escapeCsv(course) + "," + marks;
        }

        private String escapeCsv(String s) {
            if (s == null)
                return "";
            return s.replace(",", "\\,");
        }

        public static Student fromCsv(String line) {
            // naive parser that handles escaped commas "\,"
            List<String> parts = new ArrayList<>();
            StringBuilder curr = new StringBuilder();
            boolean escaped = false;
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (escaped) {
                    curr.append(c);
                    escaped = false;
                } else {
                    if (c == '\\') {
                        escaped = true;
                    } else if (c == ',') {
                        parts.add(curr.toString());
                        curr.setLength(0);
                    } else {
                        curr.append(c);
                    }
                }
            }
            parts.add(curr.toString());
            if (parts.size() < 5)
                return null;
            try {
                int roll = Integer.parseInt(parts.get(0));
                String name = parts.get(1);
                String email = parts.get(2);
                String course = parts.get(3);
                double marks = Double.parseDouble(parts.get(4));
                return new Student(roll, name, email, course, marks);
            } catch (NumberFormatException e) {
                return null;
            }
        }
    }

    // ---------------- Interface for Record Actions ----------------
    interface RecordActions {
        void addStudent();

        void updateStudent();

        void deleteStudent();

        void searchStudent();

        void viewAllStudents();

        void sortByMarksDescending();

        void saveAndExit();
    }

    // ---------------- Student Manager ----------------
    static class StudentManager implements RecordActions {
        private final ArrayList<Student> students = new ArrayList<>();
        private final String filename = "students.txt";
        private final Scanner sc;

        public StudentManager(Scanner sc) {
            this.sc = sc;
            loadFromFile();
        }

        // Load data from students.txt if exists
        private void loadFromFile() {
            File file = new File(filename);
            if (!file.exists()) {
                // no file yet; start empty
                return;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Student s = Student.fromCsv(line);
                    if (s != null)
                        students.add(s);
                }
            } catch (IOException e) {
                System.out.println("Error loading file: " + e.getMessage());
            }
        }

        // Save to file (overwrite)
        private void saveToFile() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
                for (Student s : students) {
                    bw.write(s.toCsv());
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error saving file: " + e.getMessage());
            }
        }

        // Check duplicate roll
        private boolean rollExists(int roll) {
            for (Student s : students)
                if (s.getRollNo() == roll)
                    return true;
            return false;
        }

        // Find student's index by roll, -1 if not found
        private int findIndexByRoll(int roll) {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getRollNo() == roll)
                    return i;
            }
            return -1;
        }

        @Override
        public void addStudent() {
            try {
                System.out.print("Enter Roll No (integer): ");
                String rollLine = sc.nextLine().trim();
                if (rollLine.isEmpty()) {
                    System.out.println("Roll number cannot be empty.");
                    return;
                }
                int roll = Integer.parseInt(rollLine);

                if (rollExists(roll)) {
                    System.out.println("Error: Duplicate roll number. Aborting add.");
                    return;
                }

                System.out.print("Enter Name: ");
                String name = sc.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty.");
                    return;
                }

                System.out.print("Enter Email: ");
                String email = sc.nextLine().trim();
                if (email.isEmpty()) {
                    System.out.println("Email cannot be empty.");
                    return;
                }

                System.out.print("Enter Course: ");
                String course = sc.nextLine().trim();
                if (course.isEmpty()) {
                    System.out.println("Course cannot be empty.");
                    return;
                }

                System.out.print("Enter Marks (0 - 100): ");
                String marksLine = sc.nextLine().trim();
                double marks = Double.parseDouble(marksLine);
                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                    return;
                }

                // simulate loading
                Thread t = new Thread(new Loader("Adding student", 1200));
                t.start();
                try {
                    t.join();
                } catch (InterruptedException ignored) {
                }

                Student s = new Student(roll, name, email, course, marks);
                students.add(s);
                System.out.println("Student added successfully.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid number format: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error while adding student: " + e.getMessage());
            }
        }

        @Override
        public void updateStudent() {
            try {
                System.out.print("Enter Roll No to update: ");
                int roll = Integer.parseInt(sc.nextLine().trim());
                int idx = findIndexByRoll(roll);
                if (idx == -1)
                    throw new StudentNotFoundException("Student with roll " + roll + " not found.");

                Student s = students.get(idx);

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
                String marksLine = sc.nextLine().trim();
                if (!marksLine.isEmpty()) {
                    double marks = Double.parseDouble(marksLine);
                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100. Update aborted.");
                        return;
                    }
                    s.setMarks(marks);
                }

                System.out.println("Student updated successfully.");

            } catch (StudentNotFoundException snfe) {
                System.out.println(snfe.getMessage());
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number format.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        @Override
        public void deleteStudent() {
            try {
                System.out.print("Enter Roll No to delete: ");
                int roll = Integer.parseInt(sc.nextLine().trim());
                int idx = findIndexByRoll(roll);
                if (idx == -1)
                    throw new StudentNotFoundException("Student with roll " + roll + " not found.");

                // confirm
                System.out.print("Are you sure you want to delete? (y/n): ");
                String ans = sc.nextLine().trim().toLowerCase();
                if (!ans.equals("y")) {
                    System.out.println("Delete cancelled.");
                    return;
                }

                students.remove(idx);
                System.out.println("Student deleted successfully.");

            } catch (StudentNotFoundException snfe) {
                System.out.println(snfe.getMessage());
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number format.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        @Override
        public void searchStudent() {
            try {
                System.out.print("Enter Roll No to search: ");
                int roll = Integer.parseInt(sc.nextLine().trim());
                int idx = findIndexByRoll(roll);
                if (idx == -1)
                    throw new StudentNotFoundException("Student with roll " + roll + " not found.");
                students.get(idx).displayInfo();
            } catch (StudentNotFoundException snfe) {
                System.out.println(snfe.getMessage());
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number format.");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        @Override
        public void viewAllStudents() {
            if (students.isEmpty()) {
                System.out.println("No records available.");
                return;
            }
            for (Student s : students) {
                s.displayInfo();
            }
        }

        @Override
        public void sortByMarksDescending() {
            students.sort((a, b) -> Double.compare(b.getMarks(), a.getMarks()));
            System.out.println("Students sorted by marks (descending).");
        }

        @Override
        public void saveAndExit() {
            // simulate save with loader
            Thread t = new Thread(new Loader("Saving records", 1400));
            t.start();
            try {
                t.join();
            } catch (InterruptedException ignored) {
            }
            saveToFile();
            System.out.println("Saved to file and exiting.");
        }
    }

    // ---------------- Main Menu ----------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager(sc);

        try {
            while (true) {
                System.out.println("\n===== Capstone Student Record System =====");
                System.out.println("1. Add Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Search Student");
                System.out.println("5. View All Students");
                System.out.println("6. Sort by Marks (desc)");
                System.out.println("7. Save & Exit");
                System.out.print("Enter your choice: ");

                String choiceLine = sc.nextLine().trim();
                if (choiceLine.isEmpty()) {
                    System.out.println("Choice cannot be empty.");
                    continue;
                }
                int choice;
                try {
                    choice = Integer.parseInt(choiceLine);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid choice. Enter a number.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        manager.addStudent();
                        break;
                    case 2:
                        manager.updateStudent();
                        break;
                    case 3:
                        manager.deleteStudent();
                        break;
                    case 4:
                        manager.searchStudent();
                        break;
                    case 5:
                        manager.viewAllStudents();
                        break;
                    case 6:
                        manager.sortByMarksDescending();
                        break;
                    case 7:
                        manager.saveAndExit();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } finally {
            System.out.println("Program terminated. Resources released.");
            sc.close();
        }
    }
}
