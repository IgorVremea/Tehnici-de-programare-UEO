package interfaces_shop;

import java.util.ArrayList;

public class Shop {
    private ArrayList<Angajat> angajats;

    public Shop(){
        this(new ArrayList<>());
    }
    public Shop(ArrayList<Angajat> angajats) {
        this.angajats = angajats;
    }

    public ArrayList<Angajat> getAngajats() {
        return angajats;
    }

    public void setAngajats(ArrayList<Angajat> angajats) {
        this.angajats = angajats;
    }

    public void addAngajat(Angajat angajat){
        this.angajats.add(angajat);
    }

    public static void main(String[] args) {
        Shop shop = new Shop();

        shop.addAngajat(new AngajatCasier("Costel Urechel", 228, 1));
        shop.addAngajat(new AngajatCasier("Adela :)", 229, 5));
        shop.addAngajat(new AngajatManager("Numele Prenumele", 11));

        for(Angajat angajat : shop.getAngajats()){
            System.out.println("\n" + angajat);
            if(angajat instanceof Manager){
                ((Manager) angajat).doManage();
            }
            if(angajat instanceof Casier){
                ((Casier) angajat).primesteBani();
                ((Casier) angajat).scaneazaProdus();
                ((Casier) angajat).spunePret();
            }
        }

    }
}
