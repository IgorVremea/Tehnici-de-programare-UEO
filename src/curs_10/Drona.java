package curs_10;

public class Drona extends Vehicul implements EVehicul, Zburator, TransportMarfa {

    private int capacitate_baterie;
    private int capacitate_maxima_marfa;
    private boolean in_aer = false;


    public Drona(int id, String producator, int viteza, int capacitate_baterie, int capacitate_maxima_marfa){
        super(id, producator, viteza);
        this.capacitate_baterie = capacitate_baterie;
        this.capacitate_maxima_marfa = capacitate_maxima_marfa;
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

    @Override
    public String toString() {
        return "Drona{" +
                "id=" + this.getId() +
                ", producator='" + this.getProducator() + '\'' +
                ", viteza_max=" + this.getViteza_max() +
                ", capacitate_baterie=" + capacitate_baterie +
                ", capacitate_maxima_marfa=" + capacitate_maxima_marfa +
                ", in_aer=" + in_aer +
                '}';
    }
}
