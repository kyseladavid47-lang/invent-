package data;

public class Lektvar extends Polozka {
    private int sila;

    public Lektvar(String nazev, int sila) {
        super(nazev);
        this.sila = sila;
    }

    @Override
    public String getTyp() {
        return "Lektvar";
    }

    @Override
    public String pouzij() {
        return "Vypil jsi lektvar, uzdravil ses o " + sila + " HP.";
    }

    @Override
    public boolean zmiziPoPouziti() {
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + ", léčí " + sila + " HP";
    }
}