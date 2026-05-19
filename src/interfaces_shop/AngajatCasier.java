package interfaces_shop;

public class AngajatCasier extends Angajat implements Casier {
    private int idCasa;


    public AngajatCasier(String name, int idAng, int idCasa) {
        super(name, idAng);
        this.idCasa = idCasa;
    }


    @Override
    public void spunePret() {
        System.out.println("Da-mi bani!");
    }

    @Override
    public void primesteBani() {
        System.out.println("Mersi pentru bani!");
    }

    @Override
    public void scaneazaProdus() {
        System.out.println("*bip*");
    }

    @Override
    public String toString() {
        return "Casier " + super.toString() + ", \'id casa: " + this.idCasa + "\'";
    }
}
