package personal;

import java.util.*;

public class faktorialDiffWay {
    int hitungFactorial(int num) {
        if (num > 1) {
            return num * hitungFactorial(num - 1);
        } else {
            return 1;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sebutkan Angka : ");
        int faktorial = input.nextInt();
        faktorialDiffWay sum = new faktorialDiffWay();
        faktorial = sum.hitungFactorial(faktorial);
        System.out.println(faktorial);
        input.close();
    }
}
