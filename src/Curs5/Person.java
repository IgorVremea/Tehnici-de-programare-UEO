package Curs5;

public class Person {
    private String name;
    private String address;
    private Faculty faculty;

    public Person(String name, String address, Faculty faculty) {
        this.name = name;
        this.address = address;
        this.faculty = faculty;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Address: " + address + ", Faculty: " + faculty;
    }
}
