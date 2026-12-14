import java.util.Scanner;

public class twoDarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // get input for rows
        System.out.print("enter rows:");
        int rows = sc.nextInt();
        // get input for columns
        System.out.print("enter columns");
        int columns = sc.nextInt();
        // create 2d array
        int[][] arr = new int[rows][columns];
        // get array elemnts
        System.out.println("enter array elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("2D array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(arr[i][j] + "  ");
            }
            System.out.println();
        }

    }

}
