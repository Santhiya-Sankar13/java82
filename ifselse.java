import java.util.Scanner;

public class ifselse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age:");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("You are eligible to vote:");
        }
        System.out.println("enter your marks:");
        int marks = sc.nextInt();
        if (marks >= 50) {
            System.out.println("you are pass");
        } else {
            System.out.println("you are fail");
        }
        sc.close();
    }

}
