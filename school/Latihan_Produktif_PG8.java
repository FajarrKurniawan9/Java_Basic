// import java.util.Scanner;

import java.util.Scanner;

public class Latihan_Produktif_PG8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // System.out.println("Hellow Mellow Potatoes");
        // greeting("Fajar");
        // System.out.println(count());
        // System.out.println("Result of 90*80 : " + triangle(90, 80));
        // System.out.println("Result of 70*20 : " + triangle(70, 20));
        // System.out.println("Result of 20*15 : " + triangle(20, 15));
        System.out.print("Masukkan nilai LuasAlas : ");
        double LA = input.nextDouble();
        System.out.print("Masukkan nilai kelilingAlas : ");
        double KA = input.nextDouble();
        System.out.print("Masukkan nilai T : ");
        double T = input.nextDouble();
        LTB(LA, KA, T);
        // Helo();
        input.close();
    }

    public static double LTB(double LA, double KA, double T) {
        Scanner input = new Scanner(System.in);
        double Rumus = (2 * LA) + (KA * T);
        System.out.println(Rumus);
        input.close();
        return Rumus;
    }

    // public static String Helo(){

    //     return "Helo";
    // }
    public static void greeting(String a) {
    System.out.println("Helloww CHTITI BANG BANG, Have A G'Day " + a);
    // return a;
    }

    // public static int count() {
    // int counting = 5 + 5;
    // // System.out.println(counting);
    // return counting;
    // }

    // public static double triangle(int a, int t) {
    // double result = a * t / 2;
    // System.out.println("Masukkan Nilai Segitiga (Alas) : ");
    // // input = input.nextInt(a);
    // return result;
    // }

    // public static void scanner() {
    // Scanner input = new Scanner(System.in);

    // input.close();
    // }
    // protected String kloter (){

    // return "";
    // }


}
