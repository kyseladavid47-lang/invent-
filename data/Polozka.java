package data;

public abstract class Polozka {
    private String nazev;

    public Polozka(String nazev) {
        this.nazev = nazev;
    }

    public String getNazev() {
        return nazev;
    }

    public abstract String getTyp();

    public abstract String pouzij();

    public boolean zmiziPoPouziti() {
        return false;
    }

    public void uplynulCas(int dny) {
    }

    public boolean jeZnicena() {
        return false;
    }

    @Override
    public String toString() {
        return getNazev() + " (" + getTyp() + ")";
    }
}