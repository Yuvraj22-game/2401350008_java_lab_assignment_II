import java.io.*;
import java.util.*;

public class Assignment4App {

    // ---------------------- STUDENT CLASS ----------------------
    static class Student {
        int rollNo;
        String name;
        double marks;

        public Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        public String toFileString() {
            return rollNo + "," + name + "," + marks;
        }

        @Override
        public String toString() {
            return "RollNo: " + rollNo + " | Name: " + name + " | Marks: " + marks;
        }
    }

    // ---------------------- STUDENT MANAGER ----------------------
    static class StudentManager {

        private ArrayList<Student> students = new ArrayList<>();
        private final String filename = "students.txt";
        private Scanner sc;

        public StudentManager(Scanner sc) {
            this.sc = sc;
            loadFromFile();
        }

        // ---------- READ ALL RECORDS FROM FILE ----------
        public void loadFromFile() {
            File file = new File(filename);

            try {
                if (!file.exists()) {
                    file.createNewFile();
                    return;
                }

                BufferedReader br = new BufferedReader(new FileReader(file));
                String line;

                while ((line = br.readLine()) != null) {
                    String parts[] = line.split(",");
                    if (parts.length == 3) {
                        int roll = Integer.parseInt(parts[0]);
                        String name = parts[1];
                        double marks = Double.parseDouble(parts[2]);
                        students.add(new Student(roll, name, marks));
                    }
                }

                br.close();
            } catch (Exception e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
        }

        // ---------- SAVE ALL RECORDS TO FILE ----------
        public void saveToFile() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
                for (Student s : students) {
                    bw.write(s.toFileString());
                    bw.newLine();
                }
                System.out.println("Records saved successfully.");
            } catch (IOException e) {
                System.out.println("Error saving file: " + e.getMessage());
            }
        }

        // ---------- ADD NEW STUDENT ----------
        public void addStudent() {
            try {
                System.out.print("Enter Roll No: ");
                int roll = Integer.parseInt(sc.nextLine().trim());

                System.out.print("Enter Name: ");
                String name = sc.nextLine().trim();

                System.out.print("Enter Marks: ");
                double marks = Double.parseDouble(sc.nextLine().trim());

                students.add(new Student(roll, name, marks));
                System.out.println("Student added successfully.\n");

            } catch (Exception e) {
                System.out.println("Invalid input. Try again.\n");
            }
        }

        // ---------- DISPLAY USING ITERATOR ----------
        public void displayStudents() {
            if (students.isEmpty()) {
                System.out.println("No students available.\n");
                return;
            }

            System.out.println("\n--- Student Records ---");
            Iterator<Student> it = students.iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
            }
            System.out.println();
        }

        // ---------- SORT BY MARKS USING COMPARATOR ----------
        public void sortByMarks() {
            students.sort(Comparator.comparingDouble(s -> s.marks));
            System.out.println("Sorted by marks (ascending).\n");
        }

        // ---------- FILE ATTRIBUTES ----------
        public void showFileInfo() {
            File file = new File(filename);

            System.out.println("------ File Attributes ------");
            System.out.println("File Name: " + file.getName());
            System.out.println("Absolute Path: " + file.getAbsolutePath());
            System.out.println("File Size: " + file.length() + " bytes");
            System.out.println("Last Modified: " + new Date(file.lastModified()));
            System.out.println("-----------------------------\n");
        }

        // ---------- RANDOM ACCESS FILE READING ----------
        public void readRandom() {
            try {
                RandomAccessFile raf = new RandomAccessFile(filename, "r");
                System.out.print("Enter byte position to read from: ");
                long pos = Long.parseLong(sc.nextLine().trim());

                if (pos < 0 || pos >= raf.length()) {
                    System.out.println("Invalid random position.\n");
                    raf.close();
                    return;
                }

                raf.seek(pos);
                String line = raf.readLine();

                System.out.println("Random read output:");
                System.out.println(line + "\n");

                raf.close();
            } catch (Exception e) {
                System.out.println("Random access error: " + e.getMessage());
            }
        }
    }

    // ---------------------- MAIN MENU ----------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager(sc);

        while (true) {
            System.out.println("===== Student Management System (File + Collections) =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Sort Students by Marks");
            System.out.println("4. Show File Details");
            System.out.println("5. Random File Read");
            System.out.println("6. Save & Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    sm.addStudent();
                    break;
                case "2":
                    sm.displayStudents();
                    break;
                case "3":
                    sm.sortByMarks();
                    break;
                case "4":
                    sm.showFileInfo();
                    break;
                case "5":
                    sm.readRandom();
                    break;
                case "6":
                    sm.saveToFile();
                    System.out.println("Exiting system...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}
