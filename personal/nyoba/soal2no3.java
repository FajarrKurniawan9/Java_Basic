package personal.nyoba;
import java.util.Scanner;
import java.util.Random;

public class soal2no3 {
    public static void main(String[] args) {
        Random n1 = new Random();
        boolean hitung = true;
        // while (hitung) {
        //     menghitung(n1);
        // }
        Scanner input = new Scanner(System.in);
        // int answer;
        String[] opt = { "*", "/", "%" };
        int num1 = n1.nextInt(10);
        int num2 = n1.nextInt(10);
        int opa = n1.nextInt(2);
        switch (opt[opa]){
            case "*" :
                int soal1 = num1 * num2;
            break;
            case "/" :
            int soal2 = num1 / num2;
            break;
            case "%" :
            int soal3 = num1 % num2;
            break;
        }
        // System.out.println(num1 + " " + opt[opa] + " " + num2 + ":");
        
        while (hitung){
            System.out.print("Ingin mengerjakan soal ? [Ya/Tidak] : ");
            String jawab = input.nextLine();    
            if (jawab.equalsIgnoreCase("Ya")){
                
            }

        }
       
        input.close();
    }
    
    public static void menghitung(Random n1) {
    }
}
