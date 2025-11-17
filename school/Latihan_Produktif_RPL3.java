import java.util.Scanner;

public class Latihan_Produktif_RPL3 {
    public static void main(String[] args) {
        int belanja;
        int bayar;
        int kembalian;
        // int diskon;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan total nominal belanja anda : ");
        belanja = input.nextInt();
        System.out.print("Masukkan nominal pembayaran anda : ");
        bayar = input.nextInt();
        // System.out.println("Masukkan diskon belanja (Jika ada, jika tidak, ketik
        // Tidak)");
        // diskon = input.nextInt();

        if (belanja == bayar) {
            System.out.println("Uang anda pas, barang mohon dibawa");
        } else if (belanja < bayar) {
            kembalian = bayar - belanja;
            System.out.println("Kembalian anda : " + kembalian);
            System.out.println("Barang mohon dibawa");
        } else {
            System.out.println("Uang anda kurang, silahkan kurangi barang atau menambah pembayaran");
        }
        input.close();
    }
}
