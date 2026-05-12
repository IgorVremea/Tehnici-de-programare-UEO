package Curs5;

public class Main5 {
    public static void main(String[] args) {
        Faculty ie = new Faculty("Informatics", 3);
        Student igor = new Student("Igor", "Balti", ie, 1);

        System.out.println(igor);
    }

}
