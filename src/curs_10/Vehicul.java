package curs_10;

public abstract class Vehicul {
    private int id;
    private String producator;
    private int viteza_max;

    public Vehicul(int id, String producator, int viteza){
        this.id = id;
        this.producator = producator;
        this.viteza_max = viteza_max;
    }
    
    //getters + setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProducator() {
        return producator;
    }

    public int getViteza_max() {
        return viteza_max;
    }

    public void setViteza_max(int viteza_max) {
        this.viteza_max = viteza_max;
    }

    public String toString(){
        return "";
    }
    public boolean equals(Vehicul v){
        return this.getId() == v.getId();
    }

}
