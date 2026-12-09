import java.util.Scanner;

public class practicelargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number1");
        int number1 = sc.nextInt();
        System.out.println("enter the number2");
        int number2 = sc.nextInt();
        if (number1 > number2) {
            System.out.println("number1 is largest:" + " " + number1);
        } else {
            System.out.println("number2 is largest:" + " " + number2);
        }
        sc.close();

    }

}
