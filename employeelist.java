import java.util.*;
import java.util.Scanner;

public class employeelist {
    public static void main(String[] args) {
        ArrayList<Integer> empsalary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter the employee salary " + i + ":");
            int salary = sc.nextInt();
            empsalary.add(salary);
        }
        System.out.println("All salary: " + empsalary);
        System.out.println("Contains fixed: " + empsalary.contains(25000));
        System.out.println("Size of list: " + empsalary.size());
        empsalary.set(2, 50000);
        System.out.println("All final salary: " + empsalary);
        sc.close();
    }
}
