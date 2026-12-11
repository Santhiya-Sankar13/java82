import java.util.Scanner;

public class primenumber {
    public static void main(String[] main) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number");
        int n = sc.nextInt();
        boolean isPrime = true;
        if (n <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if (isPrime) {
            System.out.println(n + " " + "it is prime number");
        } else {
            System.out.println(n + " " + "it is not a prime number");
        }
        sc.close();

    }

}
