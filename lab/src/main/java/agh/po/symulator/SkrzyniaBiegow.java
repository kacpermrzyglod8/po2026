package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;
    private double[] przelozenia = {0, 0.4, 0.6, 0.8, 1.0, 1.2, 1.4};

    public double getAktPrzelozenie() {
        return przelozenia[aktualnyBieg];
    }

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        if (iloscBiegow < 1 || iloscBiegow >= przelozenia.length) {
            throw new IllegalArgumentException(
                    "Ilość biegów musi być z zakresu 1-" + (przelozenia.length - 1) + ", podano: " + iloscBiegow);
        }
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    private void sprawdzSprzeglo() {
        if (!sprzeglo.stanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła");
        }
    }

    public void zwiekszBieg() {
        sprawdzSprzeglo();
        if (this.aktualnyBieg < this.iloscBiegow) this.aktualnyBieg++;
    }

    public void zmniejszBieg() {
        sprawdzSprzeglo();
        if (this.aktualnyBieg > 0) this.aktualnyBieg--;
    }

    public void zerujBieg() {
        this.aktualnyBieg = 0;
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}
