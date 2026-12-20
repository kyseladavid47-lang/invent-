package inventar;

import data.*;
import java.util.ArrayList;

public class Inventar {
    private ArrayList<Polozka> polozky = new ArrayList<>();

    // vrací kopii, aby se zvenku nedalo zapisovat do vnitřního seznamu
    public Polozka[] getPolozky() {
        return polozky.toArray(new Polozka[0]);
    }

    public Polozka getPolozka(int index) {
        if (index < 0 || index >= polozky.size())
            return null;
        return polozky.get(index);
    }

    public void pridej(Polozka p) {
        polozky.add(p);
    }

    public void odeber(Polozka p) {
        polozky.remove(p);
    }

    public String pouzij(Polozka p) {
        String text = p.pouzij(); // každá položka se použije po svém
        if (p.zmiziPoPouziti())
            polozky.remove(p);
        return text;
    }

    public void uplynulCas(int dny) {
        for (Polozka p : polozky)
            p.uplynulCas(dny);
    }

    // jde se od konce, aby se po smazání nepřeskočila další položka
    public int vyhodZnicene() {
        int pocet = 0;
        for (int i = polozky.size() - 1; i >= 0; i--) {
            if (polozky.get(i).jeZnicena()) {
                polozky.remove(i);
                pocet++;
            }
        }
        return pocet;
    }
}