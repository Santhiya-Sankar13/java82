import java.util.Scanner;

public class matrixsub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter rows:");
        int rows = sc.nextInt();
        System.out.print("enter columns:");
        int columns = sc.nextInt();
        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] c = new int[rows][columns];
        System.out.println("enter first matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter second matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                c[i][j] = a[i][j] - b[i][j];
            }
        }
        System.out.println("subtraction result:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();

    }

}
