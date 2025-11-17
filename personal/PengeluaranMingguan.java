package personal;

import java.util.Scanner;

public class PengeluaranMingguan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int anggaran, pengeluaran, totalpengeluaran = 0;
        System.out.print("Uang mingguan yang anda dapatkan sebesar Rp.");
        anggaran = input.nextInt();
        for (int i = 1; i <= 5; i++) {
            // boolean validasiInput = false;
            // while (!validasiInput) {
            pengeluaran = 0;
            System.out.print("Pengeluaran pada hari ke-" + i + " : Rp.");
            pengeluaran = input.nextInt();
            totalpengeluaran += pengeluaran;
            if (anggaran < pengeluaran) {
                System.out.println("Pengeluaran harian anda melebihi anggaran mingguan anda");
                i--;
                System.out.print("Masukkan pengeluaran lagi yang anda mau keluarkan : ");
                input.next();
                pengeluaran = input.nextInt();
                totalpengeluaran += pengeluaran;
                break;
            } else if (anggaran == totalpengeluaran) {
                i += 10;
                System.out.println("Total pengeluaran anda minggu ini adalah : Rp." + totalpengeluaran);
                // validasiInput = true;
            }
        }

        // }
        // if (input.equals()) {
        // validasiInput = 1;
        // System.out.println("Pengeluaran harian anda melebihi anggaran mingguan
        // anda");
        // i--;
        // System.out.println("Masukkan pengeluaran lagi yang anda mau keluarkan");
        // input.next();
        // break;
        // } else {
        // validasiInput = 2;
        // System.out.println("Uang anggaran anda habis pada hari ke-"
        // + i);
        // break;
        // }
        // if (anggaran > totalpengeluaran) {
        // }
        input.close();
    }
}
