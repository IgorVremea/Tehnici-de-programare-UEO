package curs_10;

import java.util.HashSet;

public class SmartCity {
    private HashSet<Vehicul> vehicule;

    public SmartCity(){
        this(new HashSet<>());
    }
    public SmartCity(HashSet<Vehicul> vehicule) {
        this.vehicule = vehicule;
    }

    public void addVehicul(Vehicul v){
        vehicule.add(v);
    }
    public void stergeVehicul(Vehicul v){
        vehicule.remove(v);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("SmartCity cu").append(vehicule.size()).append(" vehicule\n");
        for(Vehicul v : vehicule) {
            sb.append("\t").append(v.toString()).append("\n");
        }
        return sb.toString();
    }

    public String afisareVehiculeElectrice(){
        StringBuilder sb = new StringBuilder("Vehicule electrice:\n");
        for(Vehicul v : vehicule){
            if(v instanceof EVehicul){
                sb.append("\t").append(v).append('\n');
            }
        }
        return sb.toString();
    }

    public String afisareVehicule(String tip){
        StringBuilder sb = new StringBuilder("Vehicule electrice:\n");
        for(Vehicul vehicul : vehicule){
            try{
                if(Class.forName("curs_10."+tip).isAssignableFrom(vehicul.getClass())){
                    sb.append("\t").append(vehicul).append('\n');
                }
            } catch (Exception e){
//                System.out.println("Problem: " + e.getMessage());
            }

        }
        return sb.toString();
    }
}
