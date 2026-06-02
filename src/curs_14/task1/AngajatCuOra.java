package curs_14.task1;

public class AngajatCuOra extends Angajat{
    private int oreLucrate;
    public AngajatCuOra(String nume, double salariu, int oreLucrate){
        super(nume, salariu);
        this.oreLucrate = oreLucrate;
    }

    public void adaugaOre(int ore){
        this.oreLucrate+=ore;
    }
    @Override
    public double calculSalar() {
        return this.getSalariu() * oreLucrate;
    }
}
