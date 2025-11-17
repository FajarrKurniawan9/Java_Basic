import java.util.Scanner;

public class Latihan_Produktif_RPL6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean mengulang = false;
        String seragamMoklet;
        System.out.print("Ingin Melihat Seragam yang dipakai di SMK Moklet Malang ? [Ya/Tidak] : ");
        seragamMoklet = input.next();
        if (seragamMoklet.equalsIgnoreCase("tidak")) {
            System.out.println("Oke");
            mengulang = true;
        } else if (seragamMoklet.equalsIgnoreCase("ya")) {
            mengulang = false;
        } else {
            System.out.println("Input Tidak Valid");
            mengulang = true;
        }
        while (mengulang == false) {
            String namaHari, pakaiJas, bajuAdat, ulang, prajib;
            int inputUlang = 0;
            System.out.print("Masukkan Nama hari : ");
            namaHari = input.next();

            if (namaHari.equalsIgnoreCase("Senin")) {
                System.out.print("Awal Bulan ? [Ya/Tidak] : ");
                pakaiJas = input.next();
                if (pakaiJas.equalsIgnoreCase("ya")) {
                    System.out.println("Pakaianmu Putih-Putih dan menggunakan almamater jas sekolah");
                } else if (pakaiJas.equalsIgnoreCase("tidak")) {
                    System.out.println("Pakaianmu Putih-Putih");
                } else {
                    System.out.println("Input tidak valid");
                    inputUlang++;

                }
            } else if (namaHari.equalsIgnoreCase("selasa")) {
                System.out.println("Pakaianmu Putih Abu dan menggunakan vest");
            } else if (namaHari.equalsIgnoreCase("rabu")) {
                System.out.println("Pakaianmu memakai baju angkatan");
            } else if (namaHari.equalsIgnoreCase("kamis")) {
                System.out.print("Akhir Bulan ? [Ya/Tidak] : ");
                bajuAdat = input.next();
                if (bajuAdat.equalsIgnoreCase("ya")) {
                    System.out.println("Pakaianmu baju adat");
                } else if (bajuAdat.equalsIgnoreCase("tidak")) {
                    System.out.println("Pakaianmu batik telkom malang");
                } else {
                    System.out.println("Input tidak valid");
                    inputUlang++;

                }
            } else if (namaHari.equalsIgnoreCase("jumat")) {
                System.out.println("Pakaianmu baju pramuka lengkap");
            } else if (namaHari.equalsIgnoreCase("sabtu")) {
                System.out.print("Pramuka Wajib ? [Ya/Tidak] : ");
                prajib = input.next();
                if (prajib.equalsIgnoreCase("ya")) {
                    System.out.println("Pakaianmu Masih Pramuka");
                } else if (prajib.equalsIgnoreCase("tidak")) {
                    System.out.println("Pakaianmu Bebas (Libur Bos)");
                } else {
                    System.out.println("Input tidak valid");
                    inputUlang++;
                }
            } else {
                System.out.println("Input Tidak Valid/Tidak ada");
                inputUlang++;
            }
            if (inputUlang == 0) {

                System.out.println("Ingin melihat seragam hari lain ? [Ya/Tidak]");
                ulang = input.next();
                if (ulang.equalsIgnoreCase("tidak")) {
                    mengulang = true;
                }

            } else {
                System.out.println("Masukkan Value yang Valid");
            }

        }

        input.close();
    }

}
