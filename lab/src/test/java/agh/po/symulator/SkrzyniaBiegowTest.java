package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SkrzyniaBiegowTest {

    @Test(expected = IllegalStateException.class)
    public void zwiekszBiegBezSprzeglaRzucaWyjatek() {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "Z5", 5, sprzeglo);
        skrzynia.zwiekszBieg();
    }

    @Test(expected = IllegalStateException.class)
    public void zmniejszBiegBezSprzeglaRzucaWyjatek() {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "Z5", 5, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();
        skrzynia.zmniejszBieg();
    }

    @Test
    public void zmianaBieguZeSprzeglem() {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "Z5", 5, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());
        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());
    }
}
