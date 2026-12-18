
import java.util.Random;
import java.util.Scanner;

public class rockpaper {
    public static void main(String[] args) {

        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        // Computer randomly selects 1, 2 or 3
        int number = r.nextInt(3) + 1;

        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice: ");
        int user = sc.nextInt();

        // Validate user choice
        if (user < 1 || user > 3) {
            System.out.println("Invalid Choice!");
        } else {

            // Display computer selection
            System.out.print("Computer Selection: ");

            if (number == 1) {
                System.out.println("Rock");
            } else if (number == 2) {
                System.out.println("Paper");
            } else {
                System.out.println("Scissors");
            }

            // Check winner
            if (user == number) {
                System.out.println("Match Draw!");
            } else if ((user == 1 && number == 3) ||
                    (user == 2 && number == 1) ||
                    (user == 3 && number == 2)) {

                System.out.println("You Win!");
            } else {
                System.out.println("Computer Wins!");
            }
        }

        sc.close();
    }
}
