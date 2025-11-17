package ukl2025;

import java.util.*;

public class nyoba {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Jumlah Bintang : ");
        int bintang = input.nextInt();
        // Bintang Kiri
        // for (int i = 0; i <= bintang; i++) {
        // for (int j = 0; j <= i; j++) {
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // Bintang Kanan
        // for (int i = 0; i <= bintang; i++) {
        // for (int s = bintang; s >= i; s--){
        // System.out.print(" ");
        // }
        // for (int j = 0; j <= i; j++) {
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        for (int i = 0; i <= bintang; i++) {
            for (int s = bintang; s >= i; s--) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            for (int l = bintang; l >= i; l--) {
                System.out.print(" ");
            }
            System.out.println();
        }
        input.close();
    }
}
