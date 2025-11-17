package personal;

import java.util.*;

public class basicCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean repeat = true;
        while (repeat) {
            System.out.print("Input your first num : ");
            double num1 = input.nextDouble();
            System.out.print("Input your second num : ");
            double num2 = input.nextDouble();
            System.out.println("1. Plus\n2. Minus\n3. Times\n4. Divide");
            System.out.print("Answer : ");
            int answer1 = input.nextInt();
            switch (answer1) {
                case 1:
                    System.out.println(num1+num2);
                    break;
                case 2:
                    System.out.println(num1-num2);
                    break;
                case 3:
                    System.out.println(num1*num2);
                    break;
                case 4:
                    System.out.println(num1/num2);
                    break;
                default:
                    System.out.println("Input Error : Invalid Answer");
                    break;
            }
            System.out.print("Wanna calculate another number ? [Yes/No] : ");
            String answer2 = input.next();
            if (answer2.equalsIgnoreCase("yes")){
                repeat = true;
            }else if(answer2.equalsIgnoreCase("no")){
                repeat = false;
            }else{
                System.out.println("Input Invalid : Forced Stop Program!");
                repeat = false;
            }
        }

        input.close();
    }
}
