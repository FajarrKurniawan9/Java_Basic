import java.util.Scanner;

public class Latihan_Produktif_RPL2 {
    public static void main(String[] args) {
        int masuk = 10;
        String kehadiran;
        Scanner input = new Scanner(System.in);

        if (masuk == 11) {
            System.out.println("Anda datang ontime");
        } else {
            if (masuk > 11) {
                System.out.print("Sebutkan alasan terlambat/tidak masuk kelas : ");
                kehadiran = input.next();
                System.out.println("Alasan anda terlambat/tidak masuk adalah : " + kehadiran);
            } else if (masuk < 11) {
                System.out.println("Anda datang terlalu cepat");
            }
        }
        input.close();
    }
}
