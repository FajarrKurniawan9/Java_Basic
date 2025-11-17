package personal;
import java.util.*;

public class faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1;
        int hasil = 1;
        System.out.print("Input No:");
        n1 = input.nextInt();
        for (int i = 1; i <= n1; i++) {
            hasil *= i;
        }
        System.out.print("Hasilnya :" + hasil);
        input.close();
    }
}
