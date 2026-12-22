// hiearchical
public class grocery {
    void buy() {
        System.out.println("grocery is in stock");
    }

    public static void main(String[] args) {
        grocery g = new grocery();
        Dress d = new Dress();
        bricks b = new bricks();
        g.buy();
        d.need();
        b.stone();

    }
}

class Dress extends grocery {
    void need() {
        System.out.println("clothes is available");
    }
}

class bricks extends grocery {
    void stone() {
        System.out.println("bricks are strong");
    }
}