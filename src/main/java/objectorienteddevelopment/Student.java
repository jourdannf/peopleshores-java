package objectorienteddevelopment;

public class Student {
    private String firstname;
    private String surname;
    private int studentID;

    Student(String firstname, String surname, int studentID){
        this.firstname = firstname;
        this.surname = surname;
        this.studentID = studentID;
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
}
