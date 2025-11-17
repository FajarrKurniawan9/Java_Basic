package personal;
import java.util.Scanner;

public class PengeluaranBulanan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        double anggaranMingguan = 0;
        double totalPengeluaran = 0;
        int jumlahHari = 7;
        // double anggaranHarian = anggaranBulanan / jumlahHari;

        // Memasukkan pengeluaran harian
        System.out.println("Masukkan Uang Mingguan : ");
        anggaranMingguan = input.nextDouble();
        for (int i = 1; i <= jumlahHari; i++) {
            double pengeluaranHarian = 0;
            boolean inputValid = false;
            while (!inputValid) {
                System.out.print("Masukkan pengeluaran hari ke-" + i + ": Rp ");
                pengeluaranHarian = input.nextDouble();
                
            }
            if (input.hasNextDouble()) {
                System.out.print("Masukkan pengeluaran hari ke-" + i + ": Rp ");
                pengeluaranHarian = input.nextDouble();
            } else {
            }
            totalPengeluaran += pengeluaranHarian;
            // Mengecek apakah pengeluaran harian melebihi anggaran harian
            if (pengeluaranHarian > anggaranMingguan) {
                System.out.println("Peringatan: Pengeluaran hari ini melebihi anggaran harian yang diestimasi.");
                i--;
                totalPengeluaran -= pengeluaranHarian;
                System.out.println("Masukkan Lagi Pengeluaran yang pas");
                totalPengeluaran += pengeluaranHarian;
            } else if (pengeluaranHarian == anggaranMingguan) {
                i += 10;
                System.out.println("Uang Mingguan Habis, Puasa yaa");
            }
        }

        // Menampilkan total pengeluaran
        System.out.println("Total Pengeluaran Bulanan: Rp " + totalPengeluaran);

        // Mengecek apakah total pengeluaran melebihi anggaran bulanan
        if (totalPengeluaran > anggaranMingguan) {
            System.out.println("Peringatan: Pengeluaran bulanan melebihi anggaran yang ditetapkan.");
        } else {
            System.out.println("Pengeluaran bulanan masih dalam batas anggaran.");
        }

        input.close();
    }
}
