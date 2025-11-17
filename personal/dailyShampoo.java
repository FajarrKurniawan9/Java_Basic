package personal;

import java.util.Scanner;

public class dailyShampoo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int minggu, bulan, tanggal;
        boolean ulang = true;
        System.out.println("Halo, selamat datang di sistem menghitung kapan kamu memakai samphoo dalam 3 hari sekali");
        do {
            System.out.print("Masukkan Bulan ke berapa sekarang : ");
            bulan = input.nextInt();
            System.out.print("Masukkan minggu ke berapa sekarang : ");
            minggu = input.nextInt();
            System.out.print("Masukkan Tanggal berapa sekarang : ");
            tanggal = input.nextInt();
            hari(tanggal);
            if (bulan % 3 == 0 && minggu % 2 == 0) {

            }
        } while (ulang);
        input.close();
    }

    public static void hari(int tanggal) {
        String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jum'at", "Sabtu", "Ahad" };
        if (tanggal % 3 == 0) {
            System.out.println("Kamu Memakai Samphoo pada hari :" + hari[1]);
        } else {

        }
    }
}
