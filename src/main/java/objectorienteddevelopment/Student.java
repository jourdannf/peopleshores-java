package objectorienteddevelopment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student implements Comparable<Student> {
    private String firstname;
    private String surname;
    private int studentID;

    Student(String firstname, String surname, int studentID){
        this.firstname = firstname;
        this.surname = surname;
        this.studentID = studentID;
    }

    @Override
    public int compareTo(Student other) {
        int compareSurnames = this.surname.compareTo(other.getSurname());
        int compareFirstnames = this.firstname.compareTo(other.getFirstname());

        if (compareSurnames < 0 || compareFirstnames < 0) {
            return -1;
        }

        if (compareSurnames > 0 || compareFirstnames > 0) {
            return 1;
        }

        return 0;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstName(String firstname) {
        this.firstname = firstname;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    @Override
    public String toString() {
        return getFirstname() + " " + getSurname();
    }
}


class StudentTester {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<Student>();

        students.add(new Student("Jourdann", "Fraser", 1));
        students.add(new Student("Aidan", "Briggs", 2));
        students.add(new Student("Penelope", "Adams", 3));
        students.add(new Student("Zayn", "Harris", 4));
        students.add(new Student("Xavier", "David", 5));
        students.add(new Student("Gracie", "Adams", 6));

        Collections.sort(students);
        System.out.println(students);

        Comparator<Student> studentIDComparator = new SortByStudentID();
        students.sort(studentIDComparator);
        System.out.println(students);
    }
}
