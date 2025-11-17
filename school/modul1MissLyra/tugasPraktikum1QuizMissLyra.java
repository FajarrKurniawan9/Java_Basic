package modul1MissLyra;
import java.util.*;

// import random.uangMingguanIfForSwitchCase;

public class tugasPraktikum1QuizMissLyra {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Pilih No berapa ?\n1. Menghitung luas permukaan bola\n2. Konversi suhu\n3. Biodata diri");
        System.out.print("Input : ");
        int inpPil = input.nextInt();
        if (inpPil == 1) {
            System.out.print("Masukkan jari-jari bola (cm) : ");
            double r = input.nextDouble();
            hitungLuasPermukaanBola(r);
        } else if (inpPil == 2) {
            hitungSuhu();
        } else if (inpPil == 3) {
            System.out.println("Memunculkan Biodata diri yang akan ditanyakan, contohnya = ");
            System.out.println(
                    "Nama :\nNIS :\nTempat Lahir :\nTanggal Lahir :\nJenis Kelamin :\nAlamat di Malang :\nMotto Hidup :");
            biodataDiri();
        } else {

        }
        input.close();
    }

    public static double hitungLuasPermukaanBola(double r) {

        double luas = 4 * 3.14 * r * r;
        System.out.printf("Luas permukaan bola = " + luas);
        return luas;
    }

    public static void hitungSuhu() {
        Scanner input = new Scanner(System.in);
        double celcius, farenheit, reamur, kelvin;
        System.out.print("Masukkan suhu celcius = ");
        celcius = input.nextDouble();
        System.out.print("Celcius ke reamur adalah :");
        reamur = celcius * 4 / 5;
        System.out.println(reamur);

        System.out.print("Celcius ke farenheit adalah :");
        farenheit = (celcius * 9 / 5) + 32;
        System.out.println(farenheit);

        System.out.print("Celcius ke kelvin adalah : ");
        kelvin = celcius + 273;
        System.out.println(kelvin);
        input.close();
    }

    public static void biodataDiri() {
        Scanner input = new Scanner(System.in);
        String nama, tempatLahir, tanggalLahir, jenisKelamin, alamat, mottoHidup;
        int nis;
        System.out.print("Nama ? : ");
        nama = input.next();
        System.out.print("NIS ? :");
        nis = input.nextInt();
        System.out.print("Tempat Lahir ? : ");
        tempatLahir = input.next();
        System.out.print("Tanggal Lahir ? : ");
        tanggalLahir = input.next();
        System.out.print("Jenis Kelamin ? : ");
        jenisKelamin = input.next();
        System.out.print("Alamat di Malang ? : ");
        alamat = input.next();
        System.out.print("Motto Hidup ? : ");
        mottoHidup = input.next();
        System.out.println();
        System.out.println("Outputnya =");
        System.out.println("Nama : " + nama);
        System.out.println("NIS : " + nis);
        System.out.println("Tempat Lahir : " + tempatLahir);
        System.out.println("Tanggal Lahir : " + tanggalLahir);
        System.out.println("Jenis Kelamin : " + jenisKelamin);
        System.out.println("Alamat : " + alamat);
        System.out.println("Motto Hidup : " + mottoHidup);

        input.close();
    }
}
