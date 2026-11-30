package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public String getPozycja() {
        return "aktualna pozycja: " + x + " " + y;
    }

    public void przemiesc(double t, double v, Pozycja cel){
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx*dx + dy*dy);
        double krok = v * t;
        if(odleglosc <= krok){
            this.x = cel.x;
            this.y = cel.y;
        }
        else{
            this.x += (dx / odleglosc) * krok;
            this.y += (dy / odleglosc) * krok;
        }
    }

    public double odleglosc(Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() { return x; }
    public double getY() { return y; }
}