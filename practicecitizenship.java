import java.util.Scanner;

public class practicecitizenship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("the age is above 18:" + " " + age);
            if (age > 70) {
                System.out.println("you are eligible for senior citizenship:" + " " + age);
            } else {
                System.out.println("you are not seni0r citizenship:");
            }

        } else {
            System.out.println("you are not eligible for citizenship:" + " " + age);
        }
    }
}
