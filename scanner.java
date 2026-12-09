import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("enter your marks:");
        int marks = sc.nextInt();
        System.out.println("name" + " " + name);
        System.out.println("age" + " " + age);
        System.out.println("marks" + " " + marks);
        System.out.println("enter your favrt food:");
        String food = sc.next();
        System.out.print("enter your favrt hobby:");
        String hobby = sc.next();
        System.out.print("enter your cgpa:");
        float cgpa = sc.nextFloat();
        System.out.println("food" + " " + food);
        System.out.println("hobby" + " " + hobby);
        System.out.println("cgpa" + " " + cgpa);
        sc.close();

    }

}
