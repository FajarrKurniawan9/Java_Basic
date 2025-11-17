import java.util.Scanner;


public class Latihan_Produktif_PG12_Function {
    public static void main(String[] args) {
        System.out.println("");
        
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka alas a : ");   
        double alasA = input.nextDouble();
        System.out.print("Masukkan angka alas b : ");
        double alasB = input.nextDouble();
        System.out.print("Masukkan tinggi trapesium : ");
        double T = input.nextDouble();
        hitungLuasTrapesium(T, alasA, alasB);

        System.out.println("Masukkan angka Jari-Jari lingkaran : ");
        double R = input.nextDouble();
        hitungKelilingLingkaran(R);

        System.out.println("Masukkan bilangan yang ingin anda tampilkan : ");
        int n = input.nextInt();
        prima(n);

        input.close();
    }
    public static double hitungLuasTrapesium(double T, double alasA, double alasB){
        double hitungLuasTrapesium = ((alasA + alasB) / 2) + T;
        System.out.println(hitungLuasTrapesium); 
        return hitungLuasTrapesium;
    }

    public static double hitungKelilingLingkaran(double R){
        double hitungKelilingLingkaran = 3.14 * R * 2;
        System.out.println(hitungKelilingLingkaran);
        return hitungKelilingLingkaran;
    }

    public static void prima(int n){
        int i = 0;
        int j = 2;

        while (i < n) {
            if (j == 2 || j == 0) {
                System.out.print(j + " ");
                j++;
                i++;
            } else if (i % 2 == 0 || i % 3 == 0){
                i++;
            } else {
                System.out.println(j + "");
                j++;
                i++;
            }
        }
    }
}
