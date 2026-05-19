package curs_10;

public class EMasina extends Vehicul implements EVehicul, TransportPersoane, TransportMarfa{

    private int capacitate_baterie;
    private int numar_max_pasageri;
    private int capacitate_max_marfa;

    public EMasina(int id, String producator, int viteza, int capacitate_baterie, int numar_max_pasageri, int capacitate_max_marfa ){
        super(id, producator, viteza);
        this.capacitate_baterie = capacitate_baterie;
        this.numar_max_pasageri = numar_max_pasageri;
        this.capacitate_max_marfa = capacitate_max_marfa;
    }

    public void incarcare_baterie(int nrKWh){
        this.capacitate_baterie += nrKWh;
    }

    public int nivel_baterie(){
        return capacitate_baterie;
    }

    public int nr_max_pasgeri(){
        return this.numar_max_pasageri;
    }

    public int capacitate_maxima(){
        return this.capacitate_max_marfa;
    }

    @Override
    public String toString() {
        return "EMasina{" +
                "id=" + this.getId() +
                ", producator='" + this.getProducator() + '\'' +
                ", viteza_max=" + this.getViteza_max() +
                ", capacitate_baterie=" + capacitate_baterie +
                ", numar_max_pasageri=" + numar_max_pasageri +
                ", capacitate_max_marfa=" + capacitate_max_marfa +
                '}';
    }
}
