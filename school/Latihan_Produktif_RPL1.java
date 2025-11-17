import java.io.Console;

public class Latihan_Produktif_RPL1 {

    public static void main(String[] args) {
        int volumeBalok, panjangBalok, lebarBalok, tinggiBalok;
        Console con = System.console();
        
        System.out.println("Masukkan Nilai Panjang :");
        panjangBalok = Integer.parseInt(con.readLine());
        
        System.out.println("Masukkan Nilai Lebar :");
        lebarBalok = Integer.parseInt(con.readLine());
        
        System.out.println("Masukkan Nilai Tinggi :");
        tinggiBalok = Integer.parseInt(con.readLine());
        
        volumeBalok = panjangBalok * lebarBalok * tinggiBalok;
        System.out.println("Hasil VolumeBalok : " + volumeBalok);
    }
}