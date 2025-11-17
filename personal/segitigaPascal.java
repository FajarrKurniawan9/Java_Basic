package personal;
import java.util.*;

public class segitigaPascal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah segitiga pascal : ");
        int jumlah = input.nextInt();

        for (int i = 1; i < jumlah; i++) {
            System.out.println(i);
            // System.out.println(i);
            // System.out.println();
            for (int j = 1; j <= i; j++) {
                System.out.println(i + 1);
                for (int k = 1; k <= i; k++) {
                    System.out.println(i);
                    System.out.println(k);
                    // i++;
                }
            }
            // i++;
            // System.out.println();
        }

        input.close();
    }
}
