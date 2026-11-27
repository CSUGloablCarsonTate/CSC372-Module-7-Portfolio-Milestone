import java.util.Set;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class StudentSet {

    // LinkedHashSet to store unique student objects
    private Set<Student> students = new LinkedHashSet<>();

    // Constructor
    public StudentSet() {

        // Add the original 10 student objects to the Set
        students.add(new Student(107, "Carson Tate", "Colorado Springs, CO"));
        students.add(new Student(103, "Jalan Bash", "Sacramento, CA"));
        students.add(new Student(110, "Dillon Mung", "Placerville, CA"));
        students.add(new Student(101, "John Doe", "Tampa, FL"));
        students.add(new Student(106, "Jane Doe", "Pensacola, FL"));
        students.add(new Student(109, "David Attenborough", "Boston, MA"));
        students.add(new Student(104, "Robert Downey Jr.", "Los Angeles, CA"));
        students.add(new Student(108, "Morgan Freeman", "Salem, OR"));
        students.add(new Student(102, "Vin Diesel", "Anaheim, CA"));
        students.add(new Student(105, "Christopher Lee", "Washington, DC"));
    }

    // Return students in their original insertion order
    public Set<Student> getStudents() {
        return new LinkedHashSet<>(students);
    }

    // Sort students alphabetically by name
    public Set<Student> sortByName() {

        Set<Student> studentsByName = new TreeSet<>(new NameComparator());

        studentsByName.addAll(students);

        return studentsByName;
    }

    // Sort students numerically by roll number
    public Set<Student> sortByRollno() {

        Set<Student> studentsByRollno = new TreeSet<>(new RollNoComparator());

        studentsByRollno.addAll(students);

        return studentsByRollno;
    }

    // Add a new student to the Set
    public boolean addStudent(int rollno, String name, String address) {

        return students.add(new Student(rollno, name, address));
    }

    // Remove a student using their roll number
    public boolean removeStudent(int rollno) {

        return students.removeIf(student -> student.getRollno() == rollno);
    }

    // Return the total number of students
    public int getStudentCount() {

        return students.size();
    }
}