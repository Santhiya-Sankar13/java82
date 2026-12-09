import java.util.Scanner;

public class positivenegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int number = sc.nextInt();
        if (number > 0) {
            System.out.println("it is positive");
        } else {
            System.out.println("it is negative");

        }
    }

}
