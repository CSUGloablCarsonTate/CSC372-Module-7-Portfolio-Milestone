import java.util.Comparator;

public class NameComparator implements Comparator<Student> {

    @Override
    public int compare(Student student1, Student student2) {

        // Compare student's names in alphabetical order
        int nameComparison = student1.getName()
                .compareToIgnoreCase(student2.getName());

        // If students have the same name then compare their roll numbers
        if (nameComparison == 0) {
            return Integer.compare(student1.getRollno(),
                    student2.getRollno());
        }

        return nameComparison;
    }
}