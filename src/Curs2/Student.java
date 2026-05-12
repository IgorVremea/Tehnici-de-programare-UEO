package Curs2;

public class Student {
    private final String university = "Emanuel Uneiversity of Oradea";
    private static int numberOfEnrolledStudent = 0;
    private String name;
    private int yearOfStudies = 1;

    public Student(String name, int yearOfStudies) {
        this.name = name;
        this.yearOfStudies = yearOfStudies;
        numberOfEnrolledStudent++;
    }

    public Student(String name){
        this(name, 1);
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYearOfStudies() {
        return yearOfStudies;
    }

    public void setYearOfStudies(int yearOfStudies) {
        this.yearOfStudies = yearOfStudies;
    }

    public static void main(String[] args) throws Exception{
        Student student = new Student("Igor");

        System.out.println(String.format("Hello %s. Your number is %d", student.name, student.numberOfEnrolledStudent));
    }
}
