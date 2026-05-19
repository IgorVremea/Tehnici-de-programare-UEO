package interfaces_shop;

public class Angajat {
    private String name;
    private int idAng;

    public Angajat(String name, int idAng) {
        this.name = name;
        this.idAng = idAng;
    }

    @Override
    public String toString() {
        return "Angajat: " +
                "name='" + name + '\'' +
                ", idAng='" + idAng + '\'';
    }
}
