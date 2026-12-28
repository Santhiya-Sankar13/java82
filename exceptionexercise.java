public class exceptionexercise {
    public static void main(String[] args) {
        int age = 20;
        try {
            if (age < 18) {
                throw new ArithmeticException("not eligible to vote");
            }
            System.out.println("eligible to vote");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
