import java.util.Comparator;

public class RollNoComparator implements Comparator<Student> {

    @Override
    public int compare(Student student1, Student student2) {

        // Compare student's roll numbers in  numerical order
        return Integer.compare(student1.getRollno(), student2.getRollno());
    }
}