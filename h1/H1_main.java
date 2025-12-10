package h1;

public class H1_main {
    public static void main(String[] args) {

        Bruch b1 = new Bruch(125, 5);
        Bruch b2 = new Bruch(25, 1);

        b1.shorten();

        System.out.println("b1 gleich b2? " + b1.hasSameValueAs(b2));
    }
}
