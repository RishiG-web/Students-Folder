import java.io.*;
import java.util.*;

public class StudentRecordSystem {

    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Record System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    updateStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }

    // Add student
    static void addStudent(Scanner sc) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            Student s = new Student(roll, name, marks);
            fw.write(s.toFileString() + "\n");
            fw.close();

            System.out.println("Student added successfully!");
        } catch (IOException e) {
            System.out.println("Error while writing to file.");
        }
    }

    // View students
    static void viewStudents() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No records found.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\nRoll No\tName\tMarks");
            System.out.println("--------------------------");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println(data[0] + "\t" + data[1] + "\t" + data[2]);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // Update student
    static void updateStudent(Scanner sc) {
        try {
            File file = new File(FILE_NAME);
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(file));
            FileWriter fw = new FileWriter(tempFile);

            System.out.print("Enter Roll No to update: ");
            int roll = sc.nextInt();
            sc.nextLine();

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (Integer.parseInt(data[0]) == roll) {
                    found = true;
                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter New Marks: ");
                    int marks = sc.nextInt();

                    fw.write(roll + "," + name + "," + marks + "\n");
                } else {
                    fw.write(line + "\n");
                }
            }

            br.close();
            fw.close();

            file.delete();
            tempFile.renameTo(file);

            if (found)
                System.out.println("Student record updated.");
            else
                System.out.println("Student not found.");

        } catch (IOException e) {
            System.out.println("Error updating record.");
        }
    }

    // Delete student
    static void deleteStudent(Scanner sc) {
        try {
            File file = new File(FILE_NAME);
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(file));
            FileWriter fw = new FileWriter(tempFile);

            System.out.print("Enter Roll No to delete: ");
            int roll = sc.nextInt();

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (Integer.parseInt(data[0]) == roll) {
                    found = true;
                    continue;
                }
                fw.write(line + "\n");
            }

            br.close();
            fw.close();

            file.delete();
            tempFile.renameTo(file);

            if (found)
                System.out.println("Student record deleted.");
            else
                System.out.println("Student not found.");

        } catch (IOException e) {
            System.out.println("Error deleting record.");
        }
    }
}