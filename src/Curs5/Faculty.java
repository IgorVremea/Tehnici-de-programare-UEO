package Curs5;

public class Faculty {
    private String name;
    private int nrOfStudyYears;

    public Faculty(String name, int nrOfStudyYears) {
        this.name = name;
        this.nrOfStudyYears = nrOfStudyYears;
    }

    @Override
    public String toString() {
        return name + ' ' + nrOfStudyYears + "years";
    }
}
