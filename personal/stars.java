package personal;

import java.util.*;

public class stars {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input Stars : ");
        int stars = input.nextInt();

        for (int i = 1; i <= stars; i++) {
            for (int j = 1; j <= i; i++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }

        input.close();
    }
}
