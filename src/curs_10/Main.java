package curs_10;

public class Main {
    public static void main(String[] args) {
        SmartCity sc = new SmartCity();
        sc.addVehicul(new EMasina(1, "Dacia", 180, 0, 5, 250));
        sc.addVehicul(new Autobuz(1, "Siemens", 80, 100));
        sc.addVehicul(new Drona(3, "DGI", 120, 30, 3));
        System.out.println(sc.afisareVehicule("EVehicul"));

    }
}
