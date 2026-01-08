package objectorienteddevelopment;

import java.util.Comparator;

public class SortByStudentID implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.getStudentID(), s2.getStudentID());
    }
}
