package curs_10;

public class Drona extends Vehicul implements eVehicul, Zburator, TransportMarfa {

    private int capacitate_baterie;
    private int capacitate_maxima_marfa;
    private boolean in_aer = false;


    public Drona(int id, String producator, int viteza, int capacitate_baterie, int capacitate_maxima_marfa, boolean in_aer){
        super(id, producator, viteza);
        this.capacitate_baterie = capacitate_baterie;
        this.capacitate_maxima_marfa = capacitate_maxima_marfa;
        this.in_aer = in_aer;
    }

    public void incarcare_baterie(int nrKWh){
        this.capacitate_baterie += nrKWh;
    }

    public int nivel_baterie(){
        return capacitate_baterie;
    }

    public int capacitate_maxima(){
        return this.capacitate_maxima_marfa;
    }

    public boolean decolare(){
        if(nivel_baterie() > 20){
            in_aer = true;
            return true;
        }
        return false;
    }

    public boolean aterizare(){
        if(in_aer){
            in_aer = false;
            return true;
        }
        return false;
    }

}
