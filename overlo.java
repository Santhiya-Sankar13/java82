public class overlo {
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static float add(float a, float b) {
        return a + b;
    }

    public static void main(String args[]) {
        System.out.println(add(10, 20));
        System.out.println(add(2.5f, 3.8f));
        System.out.println(add(20.5678, 4.5965));
    }

}
