public class Student {

    // Student's attributes
    private final int rollno;
    private String name;
    private String address;

    // Constructor
    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    // Getter methods
    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    // Checks for duplicate students using roll numbers
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student student = (Student) obj;

        return this.rollno == student.rollno;
    }

    // Generates a hash code using the student's roll number
    @Override
    public int hashCode() {
        return Integer.hashCode(rollno);
    }

    // Display student's information
    @Override
    public String toString() {
        return "Roll No: " + rollno +
               " | Name: " + name +
               " | Address: " + address;
    }
}