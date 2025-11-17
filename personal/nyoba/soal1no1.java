package personal.nyoba;

import java.util.Scanner;

public class soal1no1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalBayar = 0;
        double jarak, berat, panjang, tinggi, lebar;
        System.out.println("Masukkan Jaraknya : ");
        jarak = input.nextInt();
        if (jarak <= 10) {
            System.out.println("Karena Jaraknya sama atau kurang dari 10 km, harganya 4250 per kg");
            System.out.print("Masukkan berat paketnya : ");
            berat = input.nextInt();
            totalBayar += berat * 4250;
        } else if (jarak >= 10) {
            System.out.println("Karena jaraknya lebih dari 10 km, harganya 6000 per kg");
            System.out.print("Masukkan berat paketnya : ");
            berat = input.nextInt();
            totalBayar += berat * 6000;
        }
        System.out.print("Masukkan panjang paketnya : ");
        panjang = input.nextInt();
        System.out.print("Masukkan lebar paketnya : ");
        lebar = input.nextInt();
        System.out.print("Masukkan tinggi paketnya : ");
        tinggi = input.nextInt();
        
        System.out.println("Volume paketnya : " + hitungvolumepaket(panjang, lebar, tinggi) + "cm3");
        if (hitungvolumepaket(panjang, lebar, tinggi) > 100){
            System.out.println("Volume Paket lebih dari 100cm3");
            totalBayar += 50000;
            System.out.println("Jadi dikenakan biaya tambahan sebesar 50.000");
        }
        System.out.println("Total biaya pengirimannya adalah : " +totalBayar);

        input.close();
    }

    public static double hitungvolumepaket(double panjang, double lebar, double tinggi) {
        double volumepaket = panjang * lebar * tinggi;

        return volumepaket;
    }
}
