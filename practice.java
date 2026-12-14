import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // get input for SECTION
        System.out.print("enter section:");
        int section = sc.nextInt();
        // get input for rows
        System.out.print("enter rows");
        int rows = sc.nextInt();
        System.out.print("enter columns");
        int columns = sc.nextInt();
        int[][][] arr = new int[section][rows][columns];
        System.out.println("enter array elements:");
        for (int i = 0; i < section; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < columns; k++) {
                    arr[i][j][k] = sc.nextInt();

                }
            }
        }
        System.out.println("array elemnts:");
        for (int i = 0; i < section; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < columns; k++) {
                    System.out.print(arr[i][j][k] + "  ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
}
