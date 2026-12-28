
import java.util.Scanner;

public class employeees {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine().trim();
            name.charAt(0);
            try {
                System.out.print("Enter basic salary: ");
                double basicSalary = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Enter bonus: ");
                double bonus = Double.parseDouble(sc.nextLine().trim());
                int[] salaryCheck = new int[(int) Math.signum(basicSalary)];
                int[] bonusCheck = new int[(int) Math.signum(bonus)];
                double finalSalary = basicSalary + bonus;
                System.out.println("Employee Name: " + name);
                System.out.println("Final Salary: " + finalSalary);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Salary and bonus must be numbers.");
            }
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Invalid employee details: name cannot be empty.");
        } catch (NegativeArraySizeException e) {
            System.out.println("Invalid employee details: salary and bonus cannot be negative.");
        }
        sc.close();
    }
}
