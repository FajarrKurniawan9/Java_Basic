import java.util.Scanner;

public class testingPakChandraUjian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int Akademik, Keterampilan, Psikologi;
        // String[] departemen = { "Pemasaran", "Produksi", "Pemsaran" };
        System.out.println("Masukkan ");
        System.out.println("Selamat Datang di web Perusahaan MetraMekta");
        System.out.println("Silahkan Mengikuti perintah sesuai dengan ketentuan");
        System.out.print("Masukkan nilai tes akademik anda : ");
        Akademik = input.nextInt();
        System.out.print("Masukkan nilai tes keterampilan anda : ");
        Keterampilan = input.nextInt();
        System.out.print("Masukkan nilai tes Psikologi anda : ");
        Psikologi = input.nextInt();
        if (Akademik >= Keterampilan && Akademik >= Psikologi) {
            // departemen.remove(Akademik);
        } else if (Keterampilan >= Akademik && Keterampilan >= Psikologi) {

        } else if (Psikologi >= Keterampilan && Psikologi >= Akademik) {

        } else {

        }
        input.close();
    }
}
