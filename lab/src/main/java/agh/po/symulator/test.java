package agh.po.symulator;

public class test {
    public static void main(String[] args) {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(30, 40);

        double dt = 1;
        double v = 10;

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