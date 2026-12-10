package agh.po.symulator;

public class Silnik extends Komponent {
    private static final int OBROTY_JALOWE = 800;
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        if (maxObroty < OBROTY_JALOWE) {
            throw new IllegalArgumentException(
                    "Maksymalne obroty muszą wynosić co najmniej " + OBROTY_JALOWE + ", podano: " + maxObroty);
        }
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        this.obroty = OBROTY_JALOWE;
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    public void zwiekszObroty(int o) {
        if (o < 0) {
            throw new IllegalArgumentException("Wartość nie może być ujemna: " + o);
        }
        this.obroty = Math.min(maxObroty, this.obroty + o);
    }

    public void zmniejszObroty(int o) {
        if (o < 0) {
            throw new IllegalArgumentException("Wartość nie może być ujemna: " + o);
        }
        this.obroty = Math.max(0, this.obroty - o);
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}
