package data;

public class Jidlo extends Polozka {
    private int trvanlivost;
    private int stari = 0;

    public Jidlo(String nazev, int trvanlivost) {
        super(nazev);
        this.trvanlivost = trvanlivost;
    }

    @Override
    public String getTyp() {
        return "Jídlo";
    }

    @Override
    public String pouzij() {
        if (jeZnicena())
            return "Snědl jsi zkažené jídlo, je ti zle.";
        return "Snědl jsi " + getNazev() + ".";
    }

    @Override
    public boolean zmiziPoPouziti() {
        return true;
    }

    @Override
    public void uplynulCas(int dny) {
        stari += dny;
    }

    @Override
    public boolean jeZnicena() {
        return stari > trvanlivost;
    }

    @Override
    public String toString() {
        return super.toString() + ", stáří " + stari + "/" + trvanlivost + " dní"
                + (jeZnicena() ? " ZKAŽENÉ" : "");
    }
}