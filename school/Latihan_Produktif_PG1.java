public class Latihan_Produktif_PG1 {
    public static void main(String[] args) {
        int var1;
        // char f;
        // float koma = 8;
        String fullName; 
        String nickName;
        String alamat;
        String smp;
        String hobi;

        fullName = "Nama saya Muhammad Fajar Kurniawan";
        alamat = "Asal saya dari Mojokerto, Mojosari, Desa Sumbertanggul";
        smp = "Asal Sekolah saya SMPI AL-AKBAR Bangsal";
        hobi = "Hobi saya Membuat Karya Tulis";
        nickName = "Fajar";

        System.out.println(fullName);
        System.out.println("Kalian bisa panggil aku " + nickName);
        System.out.println(alamat);
        System.out.println(smp);
        System.out.println("Saya sekolah di SMK Moklet");
        System.out.println("Saya suka membaca buku novel");
        System.out.println(hobi);

        var1 = 10;
        var1 *= 12;
        System.out.println("Hasil dari Perkalian : " + var1);

        var1 += 30;
        System.out.println("Hasil dari Pertambahan :" + var1);

        var1 -= 50;
        System.out.println("Hasil dari Pengurangan :" + var1);
        //
        var1 %= 5;
        System.out.println("Hasil sisa Pembagian :" + var1);

        var1 ^= 100;
        System.out.println("Hasil dari Pangkat :" + var1);

        var1 = 5;
        var1 = var1 % 12;
        System.out.println("Hasil dari Modulus :" + var1);

        var1 = var1 / 12;
        System.out.println("Hasil dari Pembagian :" + var1);

        // boolean hasil;
        int nilai = 75;
        if (nilai < 75) {
            System.out.println("Anda tidak lulus");
        } else {
            System.out.println("Anda Lulus");
        }
        //
        nilai += 2; // 77
        System.out.println("Nilai +=  : " + nilai);
        nilai++; // 78
        System.out.println("Nilai ++ : " + nilai);
        nilai *= 2; // 156
        System.out.println("Nilai *= :" + nilai);
        nilai %= 32; // 28
        System.out.println("Nilai %= :" + nilai);

        int a = 10, b = 15;
        if (a == b) {
            System.out.println("Nilai A dan B sama");
        }
        if (a != b) {
            System.out.println("Nilai A dan B tidak sama");
        }

        String asal;
        asal = "Malang";
        if (asal == "Surabaya") {
            System.out.println("Beuhhhh Ampun Bonek");
        } else {
            System.out.println("Pasti Pendukung Arema ya.....");

            double r, phi, L;
            phi = 3.14;
            r = 7;
            L = r * phi;
            System.out.println("Hasil Lo = " + L);
        }

    }
}
