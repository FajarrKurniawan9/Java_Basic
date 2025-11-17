package personal;
import java.util.Scanner;

public class uangMingguanIfForSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int uangMingguan;
        int totalPengeluaran = 0;
        System.out.println("Masukkan uang Mingguan mu : ");
        uangMingguan = input.nextInt();
        // if (uangMingguan < totalPengeluaran) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Masukkan Pengeluaranmu hari-" + i + " : ");
            totalPengeluaran = input.nextInt();
            // switch (i) {
            // case 1 + 2 + 3 + 4 + 5:
            if (uangMingguan > totalPengeluaran) {
                System.out.println("Sisa uang Minggu Ini : " + uangMingguan + " Di Hemat ya Bosku");
            } else if (uangMingguan == totalPengeluaran) {
                System.out.println("Uangmu Habis, puasa yaa");
                i += 10;
            } else {
                System.out.println("Pengeluaran Mu kebanyakan Bro, dihabiskan atau tidak ? : ");
                String Validate = input.next();
                if (Validate.equalsIgnoreCase("Ya")) {
                    uangMingguan = 0;
                    System.out.println("Sisa Uangmu : " + uangMingguan);
                    System.out.println(totalPengeluaran);
                    System.out.println("Uangmu Habis, puasa yaa");
                    break;
                } else if (Validate.equalsIgnoreCase("Tidak")) {
                    System.out.println("Sisa Uangmu : " + uangMingguan);
                    System.out.println("Masukkan lagi uangmu :");
                }
            }

            // break;

            // default:
            // break;
            // }

        }
        // }else if(uangMingguan == totalPengeluaran) {
        System.out.println("Uangmu Habis untuk Minggu Ini, Puasa Yaa");
        // }
        input.close();
    }
}
