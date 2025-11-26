import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public void loadFromFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Data file not found. A new one will be created on save.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            students.clear();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                Student s = Student.fromCsv(line);
                if (s != null) {
                    students.add(s);
                }
            }
            System.out.println("Loaded " + students.size() + " students from file.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                bw.write(s.toCsv());
                bw.newLine();
            }
            System.out.println("Student records saved to file.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added.");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("---- Student Records ----");
        Iterator<Student> it = students.iterator(); // Using Iterator
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public void sortByMarks() {
        if (students.isEmpty()) {
            System.out.println("No student records to sort.");
            return;
        }
        Collections.sort(students, new StudentComparator());
        System.out.println("Students sorted by marks (highest first).");
    }

    public List<Student> getStudents() {
        return students;
    }
}
