package personal;

// import java.util.ArrayList;
import java.util.Scanner;

public class Random {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // ArrayList<int[]> arr = new ArrayList<int[]>();
        int rows; // Number of rows for the pyramid

        // int n = 10;

        // int[] arr = new int[n];

        // for (int i = 1; i <= n; i++) {

        // arr[0] = 1;

        // for (int j = 1; j < i; j++) {
        // arr[j] = arr[j - 1] * (i - j) / j;
        // }

        // for (int k = n - j; k > 0; k--) {
        // System.out.print(" ");
        // }
        // for (int j = 0; j < i; j++) {
        // System.out.print(arr[j]);
        // }

        // System.out.println();
        // }

        // Loop for each row
        // for (int i = 1; i <= rows; i++) {

        // // Print spaces before the stars
        // for (int j = rows - i; j > 0; j--) {
        // System.out.print(" ");
        // }

        // for (int c = 1; c < i; c++){
        // // int
        // }
        // Print stars for the current row
        // for (int k = 1; k <= i; k++) {
        // System.out.print(k);
        // }

        // // Move to the next line after each row
        // System.out.println();

        // if (i){

        // }
        // }
        // for (int i = 1; i<= 4; i++){
        // for (int j = 1; j <= i; j++){
        // System.out.print("*");
        // }
        // System.out.println();
        // }
        System.out.print("Input number: ");
        rows = input.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = (rows - i); j > 0; j--) {
                System.out.print(" ");
            }

            for (int p = 1; p <= i; p++) {
                System.out.print(1);
                if (p / 2 == 0) {
                    // System.out.print(p + 1);
                    System.out.print(p * i);
                } else if (p / 3 == 0) {
                    System.out.print(p + 2);
                }
            }
            System.out.println();
        }

        input.close();
    }

}
