package Curs5;

public class Student extends Person {
    private int yearOfStudy;

    public Student(String name, String address, Faculty faculty, int yearOfStudy) {
        super(name, address, faculty);
        this.yearOfStudy = yearOfStudy;
    }

    @Override
    public String toString() {
        return super.toString() + ", Year of Study: " + yearOfStudy;
    }
}
