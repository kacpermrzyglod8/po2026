package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PozycjaTest {

    @Test
    public void przemiesc() {

        Pozycja p1 = new Pozycja(0, 0);
        Pozycja cel1 = new Pozycja(30, 40);
        p1.przemiesc(1, 10, cel1);
        assertEquals(6.0, p1.getX(), 0.0001);
        assertEquals(8.0, p1.getY(), 0.0001);

        Pozycja p2 = new Pozycja(0, 0);
        Pozycja cel2 = new Pozycja(30, 40);
        for (int i = 0; i < 5; i++) {
            p2.przemiesc(1, 10, cel2);
        }
        assertEquals(30.0, p2.getX(), 0.0001);
        assertEquals(40.0, p2.getY(), 0.0001);

        Pozycja p3 = new Pozycja(0, 0);
        Pozycja cel3 = new Pozycja(30, 40);
        p3.przemiesc(1, 1000, cel3);
        assertEquals(30.0, p3.getX(), 0.0001);
        assertEquals(40.0, p3.getY(), 0.0001);

        Pozycja p4 = new Pozycja(1, 1);
        Pozycja cel4 = new Pozycja(5, 5);
        p4.przemiesc(1, 0, cel4);
        assertEquals(1.0, p4.getX(), 0.0001);
        assertEquals(1.0, p4.getY(), 0.0001);

        Pozycja p5 = new Pozycja(0, 0);
        Pozycja cel5 = new Pozycja(10, 0);
        p5.przemiesc(0.1, 5, cel5);
        assertEquals(0.5, p5.getX(), 0.0001);
        assertEquals(0.0, p5.getY(), 0.0001);
    }


}