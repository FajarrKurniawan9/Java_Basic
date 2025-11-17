package personal;
import java.util.Scanner;

public class xvi_TesRPL {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int anggaran, pengeluaran, totalpengeluaran = 0;
        System.out.print("Uang mingguan yang anda dapatkan sebesar Rp.");
        anggaran = input.nextInt();
        for (int hari = 1; hari <= 5; hari++) {
            System.out.print("Pengeluaran pada hari ke-" + hari + " : Rp.");
            pengeluaran = input.nextInt();
            totalpengeluaran += pengeluaran;
            if (anggaran < pengeluaran) {
                System.out.println("Pengeluaran harian anda melebihi anggaran mingguan anda");
                break;
            } else if (anggaran < totalpengeluaran) {
                System.out.println("Uang anggaran anda habis pada hari ke-"
                        + hari);
                break;
            }
        }
        if (anggaran > totalpengeluaran) {
            System.out.println("Total pengeluaran anda minggu ini adalah : Rp."
                    + totalpengeluaran);
        }
        input.close();
    }
}
