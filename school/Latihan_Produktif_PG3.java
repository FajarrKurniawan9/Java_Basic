import java.util.Scanner;

public class Latihan_Produktif_PG3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama;
        int umur;


        System.out.print("Masukkan Nama Anda :");
        nama = input.next();
        System.out.println("Nama anda :" + nama);

        System.out.print("Masukkan umur anda : ");
        umur = input.nextInt();
        System.out.println("Umur anda : " + umur);

        int luas, p, l;

        System.out.println("Masukkan Nilai Panjang :");
        p = input.nextInt();

        System.out.println("Masukkan Nilai Lebar :");
        l = input.nextInt();

        luas = p * l;
        System.out.println("Hasil : " + luas);

        int bilangan;

        System.out.println("Masukkan bilangan :");
        bilangan = input.nextInt();

        if (bilangan > 0) {
            System.out.println("Bilangannya positif");
        } else if (bilangan < 0) {
            System.out.println("Bilangannya negatif");
        } else {
            System.out.println("Bilangannya nol");
        }

        int urutan_bulan;

        System.out.println("Masukkan Urutan Bulan di Kalender dengan Nomor : ");
        urutan_bulan = input.nextInt();
        switch (urutan_bulan) {
            case 1:
                System.out.println("Januari");
                break;
            case 2:
                System.out.println("Februari");
                break;
            case 3:
                System.out.println("Maret");
                break;
            case 4:
                System.out.println("April");
                break;
            case 5:
                System.out.println("Mei");
                break;
            case 6:
                System.out.println("Juni");
                break;
            case 7:
                System.out.println("Juli");
                break;
            case 8:
                System.out.println("Agustus");
                break;
            case 9:
                System.out.println("September");
                break;
            case 10:
                System.out.println("Oktober");
                break;
            case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println("Desember");
                break;
            default:
                System.out.println("Urutan Tidak Valid");
        }
        input.close();
    }
}
