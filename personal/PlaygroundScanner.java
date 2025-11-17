package personal;

// package javaapplication1;
import java.util.Scanner;

public class PlaygroundScanner {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        // String Kategori;
        // int Harga;
        // System.out.print("Pilih kategori barang [Elektronik, Pakaian, Makanan ] : ");
        // Kategori = input.nextLine();
        // System.out.print("Masukkan harga barang : ");
        // Harga = input.nextInt();
        // System.out.println("Harga sebelum diskon : " + Harga);
        // if (Kategori.equalsIgnoreCase("Elektronik")){
        // if (Harga > 100000 ){
        // Harga /= 10;
        // }else if(Harga <= 100000 ){
        // Harga /= 5;
        // }
        // }else if (Kategori.equalsIgnoreCase("Pakaian")){
        // if (Harga > 500000){
        // Harga /= 15;
        // }else if (Harga < 500000){
        // Harga /= 10;
        // }
        // }else if (Kategori.equalsIgnoreCase("Makanan")){
        // if (Harga > 100000){
        // Harga /= 5;
        // }else if (Harga < 100000){
        // Harga /= 2;
        // }
        // }else{
        // System.out.println("Kategori tidak valid");
        // }
        // System.out.println("Harga setelah diskon : " + Harga);

        // String rumah;
        // String posisi;

        // System.out.println("Apakah anda ngekos ? ketik Ya jika betul");
        // rumah = input.next();
        // if (rumah.equalsIgnoreCase("Ya")) {
        // System.out.println("Anda kos dimana ?");
        // posisi = input.next();
        // if (posisi.equalsIgnoreCase("BelakangyaSekolah")) {
        // System.out.println("Mantap, kita sewilayah");
        // } else {
        // System.out.println("Oke Trims Infonya");
        // }
        // } else {
        // System.out.println("Apakah ada pp dari sekolah ke rumah ?");
        // }

        // int harga;
        // int bayar;
        // int kembalian;

        // System.out.println("Menu Makanan\nHarga Nasi Goreng : 12000\nHarga Mie Goreng
        // 13000\nHarga Capcay 15000");
        // System.out.print("Masukkan nominal harga (Pastikan Harga Sesuai): ");
        // harga = input.nextInt();
        // System.out.print("Masukkan nominal bayar : ");
        // bayar = input.nextInt();
        // if (harga == 12000) {
        // kembalian = bayar - harga;
        // System.out.println("Nasi Goreng : " + harga);
        // System.out.println("Bayar : " + bayar);
        // } else if (harga == 13000) {
        // kembalian = bayar - harga;
        // System.out.println("Mie Goreng : " + harga);
        // System.out.println("Bayar : " + bayar);
        // } else if (harga == 15000) {
        // kembalian = bayar - harga;
        // System.out.println("Capcay : " + harga);
        // System.out.println("Bayar : " + bayar);
        // } else {
        // kembalian = bayar;
        // System.out.println("Pesanan Tidak Jelas");
        // System.out.println("Kembalian : " + kembalian);
        // }
        // System.out.println("Kembalian : " + kembalian);
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah angka: ");
        int num = input.nextInt();
        System.out.println("Faktorial dari " + num + " adalah " + factorial(num));

        input.close();
    }

    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
}