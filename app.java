import data.*;
import inventar.Inventar;

Inventar inventar = new Inventar();

void main(String[] args) {
    inventar.pridej(new Zbran("Meč", 30));
    inventar.pridej(new Jidlo("Chleba", 3));
    inventar.pridej(new Jidlo("Sušené maso", 20));
    inventar.pridej(new Lektvar("Léčivý lektvar", 40));

    String[] menu = {
            "Vypsat inventář",
            "Přidat položku",
            "Vyhodit položku",
            "Použít položku",
            "Posunout čas",
            "Vyhodit zkažené a zničené"
    };

    int volba;
    do {
        volba = vyberMoznost(menu);
        Polozka polozka;

        switch (volba) {
            case 1:
                vypisPolozky();
                break;

            case 2:
                pridejPolozku();
                break;

            case 3:
                polozka = vyberPolozku();
                if (polozka != null) {
                    inventar.odeber(polozka);
                    IO.println("Vyhozeno");
                }
                break;

            case 4:
                polozka = vyberPolozku();
                if (polozka != null)
                    IO.println(inventar.pouzij(polozka));
                break;

            case 5:
                int dny = nactiCislo("Kolik dní uběhne: ");
                inventar.uplynulCas(dny);
                IO.println("Uběhlo " + dny + " dní.");
                break;

            case 6:
                IO.println("Vyhozeno: " + inventar.vyhodZnicene());
                break;

            default:
                break;
        }
    } while (volba != 0);
}

void pridejPolozku() {
    String[] typy = { "Jídlo", "Zbraň", "Lektvar" };
    int typ = vyberMoznost(typy);
    if (typ <= 0)
        return;

    String nazev = IO.readln("Název: ");
    switch (typ) {
        case 1:
            inventar.pridej(new Jidlo(nazev, nactiCislo("Trvanlivost (dny): ")));
            break;
        case 2:
            inventar.pridej(new Zbran(nazev, nactiCislo("Odolnost: ")));
            break;
        case 3:
            inventar.pridej(new Lektvar(nazev, nactiCislo("Síla léčení: ")));
            break;
    }
    IO.println("Zapsáno");
}

void vypisPolozky() {
    Polozka[] polozky = inventar.getPolozky();
    if (polozky.length == 0)
        IO.println("Inventář je prázdný.");
    for (int i = 0; i < polozky.length; i++)
        IO.println(String.format("%d.\t%s", i + 1, polozky[i]));
}

Polozka vyberPolozku() {
    vypisPolozky();
    Polozka polozka = inventar.getPolozka(nactiCislo("Číslo položky: ") - 1);
    if (polozka == null)
        IO.println("Taková položka není.");
    return polozka;
}

int nactiCislo(String text) {
    return Integer.parseInt(IO.readln(text));
}

int vyberMoznost(String[] moznosti) {
    int cislo = 0;
    for (String moznost : moznosti)
        IO.println(String.format("%d.\t%s", ++cislo, moznost));
    IO.println(String.format("%d.\t%s", 0, "Konec"));

    int volba = nactiCislo("Zadej volbu: ");
    return volba > cislo || volba < 0 ? -1 : volba;
}