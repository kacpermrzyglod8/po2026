package agh.po.symulator;

public class SymulacjaJazdy {
    public static void main(String[] args) {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(30, 40);

        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "Z5", 5, sprzeglo);
        Silnik silnik = new Silnik("Toyota", "T2000", 6500);

        silnik.uruchom();
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        // przelicznik obrotów na prędkość (zastępuje promień koła i przekładnię główną)
        double wspolczynnik = 0.01; //wartość własna

        double dt = 1;
        double v = silnik.getObroty() * skrzynia.getAktPrzelozenie() * wspolczynnik;

        System.out.println("obroty: " + silnik.getObroty() + ", bieg: " + skrzynia.getAktBieg()
                + ", przełożenie: " + skrzynia.getAktPrzelozenie() + ", prędkość: " + v);
        System.out.println("start: " + p.getPozycja());

        int sekunda = 0;
        while (p.odleglosc(cel) > 0) {
            p.przemiesc(dt, v, cel);
            sekunda++;
            System.out.println(p.getPozycja());
        }

        System.out.println("dojechano po " + sekunda + " s");
    }
}