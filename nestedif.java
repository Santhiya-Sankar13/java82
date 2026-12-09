import java.util.Scanner;

public class nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your mark:");
        int marks = sc.nextInt();
        if (marks >= 50) {
            System.out.println("you are pass:");
            if (marks >= 99) {
                System.out.println("you are excellent:");
            } else {
                System.out.println("improve yourself:");
            }
        } else {
            System.out.println("you are fail:");
        }
        sc.close();

    }

}
