package curs_13.task1;

public class TestExceptions {
    public static void main(String[] args) {
        try {
            checkDrivingAge(16);
        } catch(UnderAgeException e){
            System.out.println("Eroare" + e.getMessage());
        }
    }

    public static void checkDrivingAge(int age) throws UnderAgeException {
        if(age<18){
            throw new UnderAgeException();
        } else {
            System.out.println("Persmis de conducere acordat.");
        }
    }
}
