import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int number = sc.nextInt();
        if (number % 2 == 0) {
            System.out.println("it is even");
        } else {
            System.out.println("its is odd");
        }
        sc.close();

    }

}
