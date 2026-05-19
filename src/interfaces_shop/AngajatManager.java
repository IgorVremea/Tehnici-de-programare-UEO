package interfaces_shop;

public class AngajatManager extends Angajat implements Manager{

    public AngajatManager(String name, int idAng) {
        super(name, idAng);
    }

    @Override
    public void doManage() {
        System.out.println("Eu controlez TOTU pe ACI!");
    }

    @Override
    public String toString() {
        return "Manager" + super.toString();
    }
}
