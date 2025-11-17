package personal.nyoba;
import java.util.Scanner;

public class soal1no2 {
    public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    int angka;
    System.out.print("Masukkan Bilangan bulat yang ingin di cek : ");   
    angka = input.nextInt();
    if (angka % 2 == 0 || angka == 0){
        System.out.println("Angka adalah genap");
    } else {
        System.out.println("Angka adalah ganjil");
    }
    input.close();
    }
}
