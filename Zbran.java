package data;

public class Zbran extends Polozka {
    private int odolnost;

    public Zbran(String nazev, int odolnost) {
        super(nazev);
        this.odolnost = odolnost;
    }

    @Override
    public String getTyp() {
        return "Zbraň";
    }

    @Override
    public String pouzij() {
        if (jeZnicena())
            return "Zbraň je zničená, nedá se použít.";
        odolnost -= 10;
        if (odolnost < 0)
            odolnost = 0;
        return "Zaútočil jsi zbraní " + getNazev() + ", odolnost klesla na " + odolnost + ".";
    }

    @Override
    public boolean jeZnicena() {
        return odolnost == 0;
    }

    @Override
    public String toString() {
        return super.toString() + ", odolnost " + odolnost;
    }
}