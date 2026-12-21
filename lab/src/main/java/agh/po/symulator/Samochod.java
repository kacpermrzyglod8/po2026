package agh.po.symulator;

public class Samochod {
    private String model = "Domyslny";
    private String nrRejestracyjny = "-";
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    public Samochod() {
        Sprzeglo sprzeglo = new Sprzeglo("Domyslny", "Sprzeglo");
        this.silnik = new Silnik("Domyslny", "Silnik", 6000);
        this.skrzynia = new SkrzyniaBiegow("Domyslny", "Skrzynia", 5, sprzeglo);
        this.aktualnaPozycja = new Pozycja(0, 0);
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = pozycja;
    }

    public Samochod(String model, String nrRejestracyjny, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this(silnik, skrzynia, pozycja);
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
    }

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Pozycja getAktualnaPozycja() {
        return aktualnaPozycja;
    }

    @Override
    public String toString() {
        return model + " " + nrRejestracyjny;
    }

    public String opisStanu() {
        return "Samochód: obroty silnika = " + silnik.getObroty()
                + ", bieg = " + skrzynia.getAktBieg()
                + ", sprzęgło wciśnięte = " + skrzynia.getSprzeglo().stanSprzegla()
                + ", " + aktualnaPozycja.getPozycja();
    }
}