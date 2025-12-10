package h1;

public class Bruch {

    private int zaehler;
    private int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y) {
        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }
        return x;
    }

    public void shorten() {
        int g = ggT(zaehler, nenner);
        zaehler /= g;
        nenner /= g;
    }

    public boolean hasSameValueAs(Bruch b) {
       
        int g1 = ggT(this.zaehler, this.nenner);
        int g2 = ggT(b.zaehler, b.nenner);

        return (this.zaehler / g1 == b.zaehler / g2) &&
               (this.nenner / g1 == b.nenner / g2);
    }
}

