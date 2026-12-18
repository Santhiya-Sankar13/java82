import java.util.Scanner;

public class methqe2 {
    static void evenodd(int a) {
        if (a % 2 == 0) {
            System.out.println("its a even number " + a);
        } else {
            System.out.println("its a odd number " + a);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a valid number ");
        int x = sc.nextInt();

        evenodd(x);
    }

}
