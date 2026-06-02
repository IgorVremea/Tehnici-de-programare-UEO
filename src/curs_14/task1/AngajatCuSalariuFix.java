package curs_14.task1;

public class AngajatCuSalariuFix extends Angajat {
    public AngajatCuSalariuFix(String name, double salariu){
        super(name, salariu);
    }

    @Override
    public double calculSalar() {
        return this.getSalariu();
    }


}
