package personal.nyoba;
import java.util.Scanner;

public class soal3no1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Masukkan  total siswa : ");
        int totalSiswa = input.nextInt();
        float totalNilai = 0;

        for (int i = 0; i < totalSiswa; i++) {
            System.out.println("Masukkan Nilai Siswa " + (i+1) + " : ");
            int nilaiSiswa = input.nextInt();
            totalNilai += nilaiSiswa;
        }

        float rataRata = totalNilai / totalSiswa;
        System.out.println("Nilai Rata : " + rataRata);
        input.close();
    }
}
