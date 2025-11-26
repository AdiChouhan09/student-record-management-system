import java.util.Scanner;

public class Main {

    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        // Load existing records at startup
        manager.loadFromFile(FILE_NAME);

        int choice;
        do {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Sort Students by Marks");
            System.out.println("4. Show File Attributes");
            System.out.println("5. Random Access Read");
            System.out.println("6. Save & Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addStudentFlow(manager, sc);
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    manager.sortByMarks();
                    break;

                case 4:
                    FileUtility.printFileAttributes(FILE_NAME);
                    break;

                case 5:
                    System.out.print("Enter byte position to read from: ");
                    while (!sc.hasNextLong()) {
                        System.out.print("Please enter a valid number: ");
                        sc.next();
                    }
                    long pos = sc.nextLong();
                    sc.nextLine();
                    RandomAccessReader.readFromPosition(FILE_NAME, pos);
                    break;

                case 6:
                    manager.saveToFile(FILE_NAME);
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    private static void addStudentFlow(StudentManager manager, Scanner sc) {
        System.out.print("Enter roll no: ");
        int roll = readInt(sc);

        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter marks: ");
        double marks = readDouble(sc);

        Student s = new Student(roll, name, email, marks);
        manager.addStudent(s);
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine(); // consume newline
        return value;
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        double value = sc.nextDouble();
        sc.nextLine(); // consume newline
        return value;
    }
}
