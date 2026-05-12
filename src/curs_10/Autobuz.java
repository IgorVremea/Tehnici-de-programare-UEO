package curs_10;

public class Autobuz extends Vehicul implements TransportPersoane {

    private int numar_maxim_pasageri;

    public Autobuz(int id, String producator, int viteza, int numar_maxim_pasageri){
        super(id, producator, viteza);
        this.numar_maxim_pasageri = numar_maxim_pasageri;
    }

    public int nr_max_pasgeri(){
        return this.numar_maxim_pasageri;
    }

}
