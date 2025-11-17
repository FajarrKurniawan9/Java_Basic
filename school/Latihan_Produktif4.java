import java.util.Scanner;

public class Latihan_Produktif4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tono = 50;
        tono *= 0;
        if (tono == 0) {
            System.out.println("Nilai Tono sama dengan 0");
        }

        int fajar = 60;
        fajar /= 3;
        if (fajar < 0) {
            System.out.println("Nilai Fajar kurang dari 0");
        } else {
            System.out.println("Nilai Fajar  lebih dari 0");
        }
        int bilangan = 7;
        System.out.println(bilangan);
        if (bilangan == 2 || bilangan == 3 || bilangan == 5) {
            System.out.println("Bilangannya merupakan Bilangan Prima");
        } else if (bilangan < 0) {
            System.out.println("Bilangan kurang dari 0");
        } else if (bilangan > 5) {
            System.out.println("Bilangannya lebih dari 5 dan berkemungkinan prima");
        } else {
            System.out.println("Bilangan kurang dari 0 atau bukan bilangan prima");
        }

        if (bilangan > 0 && bilangan <= 9) {
            System.out.println("Bilangan merupakan satuan");
        } else if (bilangan > 10 && bilangan <= 99) {
            System.out.println("Bilangan merupakan puluhan");
        } else if (bilangan > 100 && bilangan <= 999) {
            System.out.println("Bilangan merupakan ratusan");
        } else if (bilangan > 1000 && bilangan <= 99999) {
            System.out.println("Bilangan merupakan ribuan");
        } else {
            System.out.println("Tidak terdefinisi");
        }

        String nama = "April";
        switch (nama) {
            case "Hari":
                System.out.println("Nama saya Hari");
                break;
            case "April":
                System.out.println("Nama saya Aprilia");
                break;
            default:
                System.out.println("Siapa kamu ?");
        }
        // int nomer;
        // System.out.println("Sebutkan bilangan prima 1 sampai 10");
        // nomer = input.nextInt();
        // switch (nomer){
        // case :
        // }
        // int jari = 0
        // switch (new Date().getDay()) {
        // case 0:
        // day = "Sunday";
        // break;
        // case 1:
        // day = "Monday";
        // break;
        // case 2:
        // day = "Tuesday";
        // break;
        // case 3:
        // day = "Wednesday";
        // break;
        // default :
        // System.out.println("Tf day u said ");
        // }
        System.out.println("");
        input.close();
    }
}
