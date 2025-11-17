package personal.nyoba;
import java.util.Scanner;

public class soal2no1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int angka;
        System.out.println("Masukkan angka: ");
        angka = input.nextInt();
        int total = 1;
        for (int i = angka; i > 0; i--) {
            total *= i;
        }
        System.out.println(total);
        input.close();
    }
}
