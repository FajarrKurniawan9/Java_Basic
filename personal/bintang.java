package personal;
import java.util.Scanner;

public class bintang {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int num;
        System.out.print("Masukkan Num:");
        num = input.nextInt();

        for (int i = 1; i <= num; i++){
            for (int p = 1; p <= i; p++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    
    }
}
