public class exception {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        try {
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("cannot divded by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("invalid array index");
        }
        System.out.println("program completed");

    }

}
