import java.util.Scanner;

public class KantinSekolah {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Menu makanan
        String[] menu = { "Nasi Goreng", "Mie Ayam", "Soto Ayam", "Bakso" };
        int[] harga = { 15000, 12000, 10000, 13000 };

        System.out.println("Selamat datang di Kantin Sekolah!");
        System.out.println("Berikut menu makanan yang tersedia:");

        // Menampilkan menu
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp" + harga[i]);
        }

        int totalHarga = 0;
        String pesanLagi;

        // Perulangan untuk pemesanan
        do {
            System.out.print("Pilih nomor menu yang ingin dipesan: ");
            int pilihan = scanner.nextInt();

            if (pilihan >= 1 && pilihan <= menu.length) {
                System.out.print("Berapa porsi " + menu[pilihan - 1] + " yang ingin Anda pesan? ");
                int porsi = scanner.nextInt();

                totalHarga += harga[pilihan - 1] * porsi;
                System.out.println(porsi + " porsi " + menu[pilihan - 1] + " berhasil ditambahkan.");
            } else {
                System.out.println("Pilihan tidak valid. Silakan pilih menu yang tersedia.");
            }

            System.out.print("\nApakah ingin memesan lagi? (ya/tidak): ");
            pesanLagi = scanner.next();
        } while (pesanLagi.equalsIgnoreCase("ya"));

        // Menampilkan total harga
        System.out.println("\nTotal harga yang harus dibayar: Rp" + totalHarga);
        System.out.println("Terima kasih telah memesan di Kantin Sekolah!");

        scanner.close();
    }
}