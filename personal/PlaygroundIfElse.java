package personal;
import java.util.Scanner;

public class PlaygroundIfElse {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int anggaranMingguan;
        // boolean validasiInput = false;
        // boolean totalAnggaran = true;
        int totalPengeluaran = 0;
        System.out.println("Berapa Uang Mingguan Mu ? : ");
        anggaranMingguan = input.nextInt();

        for (int i = 1; i <= 5; i++) {
            // if (anggaranMingguan <= pengeluaranHariIni) {
            // switch (i) {
            // case 1:
            System.out.println("Masukkan Pengeluaran Hari-" + i + " : ");
            int pengeluaranHariIni = input.nextInt();
            totalPengeluaran += pengeluaranHariIni;
            // if (pengeluaranHariIni > anggaranMingguan) {
            // System.out.println("Hemat Yok Hemat, Pengeluaran udah melebihi");
            // System.out.println("Masukkan lagi pengeluaranmu hari ini biar lebih hemat :
            // ");
            // i--;
            // input.next();
            // i++;
            // } else if (anggaranMingguan == totalPengeluaran) {
            // System.out.println(" Uangmu Habis");
            // break;
            // } else {
            // System.out.println("Uangmu kurang Bro buat minggu ini");
            // break;
            // }
            // break;
            // // break;
            // case 2:
            // System.out.println("Masukkan Pengeluaran Hari-" + i + " : ");
            // pengeluaranHariIni = input.nextInt();
            // totalPengeluaran += pengeluaranHariIni;
            // if (pengeluaranHariIni > anggaranMingguan) {
            // System.out.println("Hemat Yok Hemat, Pengeluaran udah melebihi");
            // System.out.println("Masukkan lagi pengeluaranmu hari ini hari ini biar lebih
            // hemat : ");
            // i--;
            // input.next();
            // i++;
            // } else if (anggaranMingguan == totalPengeluaran) {
            // System.out.println(" Uangmu Habis");
            // break;
            // } else {
            // System.out.println("Uangmu kurang Bro buat minggu ini");
            // break;
            // }
            // break;
            // case 3:
            // System.out.println("Masukkan Pengeluaran Hari-" + i + " : ");
            // pengeluaranHariIni = input.nextInt();
            // totalPengeluaran += pengeluaranHariIni;
            // if (pengeluaranHariIni > anggaranMingguan) {
            // System.out.println("Hemat Yok Hemat, Pengeluaran udah melebihi");
            // System.out.println("Masukkan lagi pengeluaranmu hari ini biar lebih hemat :
            // ");
            // i--;
            // input.next();
            // i++;
            // } else if (anggaranMingguan == totalPengeluaran) {
            // System.out.println(" Uangmu Habis");
            // break;
            // } else {
            // System.out.println("Uangmu kurang Bro buat minggu ini");
            // break;
            // }
            // break;
            // case 4:
            // System.out.println("Masukkan Pengeluaran Hari-" + i + " : ");
            // pengeluaranHariIni = input.nextInt();
            // totalPengeluaran += pengeluaranHariIni;
            // if (pengeluaranHariIni > anggaranMingguan) {
            // System.out.println("Hemat Yok Hemat, Pengeluaran udah melebihi");
            // System.out.println("Masukkan lagi pengeluaranmu hari ini biar lebih hemat :
            // ");
            // i--;
            // input.next();
            // i++;
            // } else if (anggaranMingguan == totalPengeluaran) {
            // System.out.println(" Uangmu Habis");
            // break;
            // } else {
            // System.out.println("Uangmu kurang Bro buat minggu ini");
            // break;
            // }
            // break;
            // case 5:
            // System.out.println("Masukkan Pengeluaran Hari-" + i + " : ");
            // pengeluaranHariIni = input.nextInt();
            // totalPengeluaran += pengeluaranHariIni;
            // if (pengeluaranHariIni > anggaranMingguan) {
            // System.out.println("Hemat Yok Hemat, Pengeluaran udah melebihi");
            // System.out.println("Masukkan lagi pengeluaranmu hari ini biar lebih hemat :
            // ");
            // i--;
            // input.next();
            // } else if (anggaranMingguan == totalPengeluaran) {
            // System.out.println(" Uangmu Habis");
            // break;
            // } else {
            // System.out.println("Uangmu kurang Bro buat minggu ini, puasa ya...");
            // break;
            // }
            // break;
            // default:
            // System.out.println("Input tidak valid");
            // }
            // if (anggaranMingguan == totalPengeluaran) {
            // System.out.println();
            // System.out.println("Uang Habis");
            // input.next();
            // break;
            // while (!validasiInput) {

            // if () {
            // } else if (){
            // System.out.println("Hemat broo, anggaranmu dikit, masukkan lagi pengeluaranmu
            // hari-" + i+" : ");
            // input.next();
            // } else if (anggaranMingguan < totalPengeluaran) {
            // System.out.println();
            // validasiInput = true;
            // }
            // }else{
            // System.out.println("Hemat Yok Hemat, Pengeluaran udah melebihi");
            // System.out.println("Masukkan lagi pengeluaranmu biar lebih hemat : ");
            // input.next();

            // } else if (anggaranMingguan == totalPengeluaran) {
            // System.out.println(" Uangmu Habis");
            // } else {
            // System.out.println("Uangmu kurang Bro buat minggu ini");
            // break;
            // } else {
            // System.out.println("Pengeluaranmu kebanyakan Bro, masukin ulang nilamu : ");
            // input.next();
            // }
            // }else{

            // }
            // }

            System.out.println("Total Pengeluaran minggu ini : " + totalPengeluaran);
            if (totalPengeluaran <= anggaranMingguan) {
                System.out.println("Total Pengeluaran masih dalam cakupan Uang Mingguan");
            } else if (totalPengeluaran > anggaranMingguan) {
                System.out.println("Total pengeluaran melebihi Uang Mingguan");
            }
            // int rataRataPengeluaran = totalPengeluaran / 5;
            // System.out.println("Rata Rata Pengeluaran Selama 1 Minggu adalah : " +
            // rataRataPengeluaran);

            // Scanner input = new Scanner(System.in);
            // int totalPengeluaran = 0;

            // System.out.println("Masukkan pengeluaran Anda selama seminggu:");

            // for (int hari = 1; hari <= 5; hari++) {
            // System.out.print("Hari ke-" + hari + ": Rp ");
            // int pengeluaranHariIni = input.nextInt();
            // totalPengeluaran += pengeluaranHariIni;
            // }

            // System.out.println("Total pengeluaran Anda selama seminggu: Rp " +
            // totalPengeluaran);

            // if (totalPengeluaran > 1000000) {
            // System.out.println("Anda boros minggu ini! Coba kurangi pengeluaran Anda.");
            // } else if (totalPengeluaran > 500000) {
            // System.out.println("Pengeluaran Anda cukup tinggi. Perhatikan pengeluaran
            // Anda.");
            // } else {
            // System.out.println("Pengeluaran Anda tergolong hemat. Pertahankan!");
            // }

            input.close();

        }
    }
}