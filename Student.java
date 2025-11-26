public class Student {
    private int rollNo;
    private String name;
    private String email;
    private double marks;

    public Student(int rollNo, String name, String email, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo +
                ", Name: " + name +
                ", Email: " + email +
                ", Marks: " + marks;
    }

    // For saving to file as CSV
    public String toCsv() {
        return rollNo + "," + name + "," + email + "," + marks;
    }

    // For reading from CSV line
    public static Student fromCsv(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4)
            return null;
        int roll = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        String email = parts[2].trim();
        double marks = Double.parseDouble(parts[3].trim());
        return new Student(roll, name, email, marks);
    }
}
