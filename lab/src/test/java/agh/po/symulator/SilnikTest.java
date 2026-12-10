package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SilnikTest {

    @Test
    public void uruchomIZatrzymaj() {
        Silnik s = new Silnik("Toyota", "T2000", 6500);
        assertEquals(0, s.getObroty());
        s.uruchom();
        assertEquals(800, s.getObroty());
        s.zatrzymaj();
        assertEquals(0, s.getObroty());
    }

    @Test
    public void zwiekszIZmniejszObroty() {
        Silnik s = new Silnik("Toyota", "T2000", 6500);
        s.uruchom();
        s.zwiekszObroty(1200);
        assertEquals(2000, s.getObroty());
        s.zmniejszObroty(500);
        assertEquals(1500, s.getObroty());
    }

    @Test
    public void obrotyWZakresie() {
        Silnik s = new Silnik("Toyota", "T2000", 6500);
        s.uruchom();
        s.zwiekszObroty(10000);
        assertEquals(6500, s.getObroty());
        s.zmniejszObroty(10000);
        assertEquals(0, s.getObroty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void ujemnaWartoscRzucaWyjatek() {
        Silnik s = new Silnik("Toyota", "T2000", 6500);
        s.zwiekszObroty(-100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void zaMaleMaxObrotyRzucaWyjatek() {
        new Silnik("Toyota", "T2000", 500);
    }
}
