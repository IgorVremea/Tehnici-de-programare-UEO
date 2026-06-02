package curs_13.task1;

public class UnderAgeException extends RuntimeException {
  public UnderAgeException(String message) {
    super(message);
  }

  public UnderAgeException(){
    super("Varsta minima pentru a conduce este de 18 ani");
  }


}
