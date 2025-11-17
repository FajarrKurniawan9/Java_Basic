import java.util.Scanner;

public class Latihan_Produktif_PG9 {
    public static void main(String[] args) {
        boolean running = true;
        // int counter = 0;
        String jawab, salam;
        Scanner scan = new Scanner(System.in);

        while (running) {
            System.out.println("Apakah Anda Ingin bilang sesuatu ? ");
            System.out.print("Jawab [Ya/Tidak] : ");
            jawab = scan.nextLine();
            // counter++;

            if (jawab.equalsIgnoreCase("tidak")) {
                running = false;
            } else if (jawab.equalsIgnoreCase("ya")) {
                System.out.print("Apa yang ingin kau katakan ? : ");
                salam = scan.nextLine();
                ucapan(salam);
            } else {
                System.out.println("Ngomong yang bener");
                // running = false;
            }
        }

        scan.close();
    }

    // public static int Contoh1(int nilai1) {
    // nilai1 = 1 + 3;
    // System.out.println(nilai1);
    // return nilai1;
    // }

    static void ucapan(String ucapan) {
        System.out.println(ucapan);
    }
}